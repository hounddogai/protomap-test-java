package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedFundMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedFundMetric item = BatchedFundMetrics.newBatchedFundMetric("code-667", "name-338");
        BatchedFundMetricView view = BatchedFundMetricViews.toBatchedFundMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedFundMetricViews.toBatchedFundMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
