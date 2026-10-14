package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class VarianceMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        VarianceMetric item = VarianceMetrics.newVarianceMetric("code-24", "label-724");
        VarianceMetricView view = VarianceMetricViews.toVarianceMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, VarianceMetricViews.toVarianceMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
