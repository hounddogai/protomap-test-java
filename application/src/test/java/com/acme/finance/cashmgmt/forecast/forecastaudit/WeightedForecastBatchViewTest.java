package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedForecastBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedForecastBatch item = WeightedForecastBatches.newWeightedForecastBatch("code-162", "title-621");
        WeightedForecastBatchView view = WeightedForecastBatchViews.toWeightedForecastBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedForecastBatchViews.toWeightedForecastBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
