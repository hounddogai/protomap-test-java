package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReconciliationMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReconciliationMetric item = ReconciliationMetrics.newReconciliationMetric("code-229", "label-897");
        ReconciliationMetricView view = ReconciliationMetricViews.toReconciliationMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReconciliationMetricViews.toReconciliationMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
