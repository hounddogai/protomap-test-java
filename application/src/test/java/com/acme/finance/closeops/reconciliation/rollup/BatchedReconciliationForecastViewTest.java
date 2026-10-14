package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedReconciliationForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedReconciliationForecast item = BatchedReconciliationForecasts.newBatchedReconciliationForecast("code-688", "label-779");
        BatchedReconciliationForecastView view = BatchedReconciliationForecastViews.toBatchedReconciliationForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedReconciliationForecastViews.toBatchedReconciliationForecastViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
