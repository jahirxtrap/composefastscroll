package com.jahirtrap.composefastscroll.sample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.StringRes
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.PrimaryTabRow
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.jahirtrap.composefastscroll.FastScroller
import com.jahirtrap.composefastscroll.FastScrollerDefaults
import com.jahirtrap.composefastscroll.rememberLazyGridFastScrollHelper
import com.jahirtrap.composefastscroll.rememberLazyListFastScrollHelper
import java.text.Collator
import java.util.Locale

private const val GRID_COLUMNS = 2
private val GridMargin = 12.dp
private val CellPadding = 4.dp

class SampleActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme(colorScheme = if (isSystemInDarkTheme()) darkColorScheme() else lightColorScheme()) {
                SampleScreen()
            }
        }
    }
}

private enum class SampleTab(@param:StringRes val title: Int) {
    List(R.string.tab_list),
    Grid(R.string.tab_grid),
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SampleScreen() {
    var selected by rememberSaveable { mutableStateOf(SampleTab.List) }
    val countries = remember { countryNames() }
    Scaffold(
        topBar = {
            Column {
                TopAppBar(title = { Text(stringResource(R.string.app_name)) })
                PrimaryTabRow(selectedTabIndex = selected.ordinal) {
                    SampleTab.entries.forEach { tab ->
                        Tab(
                            selected = tab == selected,
                            onClick = { selected = tab },
                            text = { Text(stringResource(tab.title)) },
                        )
                    }
                }
            }
        },
    ) { padding ->
        when (selected) {
            SampleTab.List -> CountryList(countries, padding)
            SampleTab.Grid -> CountryGrid(countries, padding)
        }
    }
}

@Composable
private fun CountryList(countries: List<String>, padding: PaddingValues) {
    val state = rememberLazyListState()
    FastScroller(
        helper = rememberLazyListFastScrollHelper(state) { countries[it].take(1) },
        style = FastScrollerDefaults.defaultStyle(
            thumbColor = MaterialTheme.colorScheme.primary,
            trackColor = FastScrollerDefaults.trackColor(MaterialTheme.colorScheme.onSurfaceVariant),
            popupTextColor = MaterialTheme.colorScheme.onPrimary,
        ),
    ) {
        LazyColumn(Modifier.fillMaxSize(), state, contentPadding = padding) {
            items(countries) { country -> ListItem { Text(country) } }
        }
    }
}

@Composable
private fun CountryGrid(countries: List<String>, padding: PaddingValues) {
    val state = rememberLazyGridState()
    FastScroller(
        helper = rememberLazyGridFastScrollHelper(state) { countries[it].take(1) },
        style = FastScrollerDefaults.md1Style(
            thumbColor = MaterialTheme.colorScheme.primary,
            trackColor = FastScrollerDefaults.trackColor(MaterialTheme.colorScheme.onSurfaceVariant),
            popupTextColor = MaterialTheme.colorScheme.onPrimary,
        ),
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(GRID_COLUMNS),
            modifier = Modifier.fillMaxSize().padding(horizontal = GridMargin),
            state = state,
            contentPadding = padding,
        ) {
            items(countries) { country ->
                OutlinedCard(Modifier.padding(CellPadding)) {
                    ListItem { Text(country, maxLines = 1, overflow = TextOverflow.Ellipsis) }
                }
            }
        }
    }
}

private fun countryNames(): List<String> =
    Locale.getISOCountries().map { Locale.Builder().setRegion(it).build().displayCountry }.sortedWith(Collator.getInstance())
