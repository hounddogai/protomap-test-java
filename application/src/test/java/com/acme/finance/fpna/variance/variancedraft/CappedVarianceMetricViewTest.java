package com.acme.finance.fpna.variance.variancedraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedVarianceMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedVarianceMetric item = CappedVarianceMetrics.newCappedVarianceMetric("code-401", "label-449");
        CappedVarianceMetricView view = CappedVarianceMetricViews.toCappedVarianceMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedVarianceMetricViews.toCappedVarianceMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
