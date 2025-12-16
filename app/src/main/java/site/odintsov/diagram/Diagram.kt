package site.odintsov.diagram

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.patrykandpatrick.vico.compose.chart.Chart
import com.patrykandpatrick.vico.compose.chart.line.lineChart
import com.patrykandpatrick.vico.core.entry.ChartEntryModelProducer
import com.patrykandpatrick.vico.core.entry.FloatEntry

@Composable
fun LineDiagram() {
    val entries = listOf(
        2f, 4f, 6f, 5f, 9f, 7f
    )

    val chartEntryModel = ChartEntryModelProducer(
        entries.mapIndexed { index, value ->
            FloatEntry(index.toFloat(), value)
        }
    )

    Chart(
        chart = lineChart(),
        chartModelProducer = chartEntryModel,
        modifier = Modifier
            .fillMaxWidth()
            .height(300.dp)
    )
}
