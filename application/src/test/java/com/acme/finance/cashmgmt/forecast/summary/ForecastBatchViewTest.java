package com.acme.finance.cashmgmt.forecast.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ForecastBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ForecastBatch item = ForecastBatches.newForecastBatch("code-252", "label-532");
        ForecastBatchView view = ForecastBatchViews.toForecastBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ForecastBatchViews.toForecastBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
