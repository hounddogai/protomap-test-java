package com.acme.finance.revrec.performanceobligation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PerformanceObligationMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PerformanceObligationMetric item = PerformanceObligationMetrics.newPerformanceObligationMetric("code-703", "title-43");
        PerformanceObligationMetricView view = PerformanceObligationMetricViews.toPerformanceObligationMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PerformanceObligationMetricViews.toPerformanceObligationMetricViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
