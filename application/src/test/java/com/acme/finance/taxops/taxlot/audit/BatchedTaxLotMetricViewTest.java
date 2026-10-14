package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedTaxLotMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedTaxLotMetric item = BatchedTaxLotMetrics.newBatchedTaxLotMetric("code-311", "label-369");
        BatchedTaxLotMetricView view = BatchedTaxLotMetricViews.toBatchedTaxLotMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedTaxLotMetricViews.toBatchedTaxLotMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
