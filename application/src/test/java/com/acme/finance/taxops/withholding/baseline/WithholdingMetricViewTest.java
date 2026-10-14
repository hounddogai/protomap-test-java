package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WithholdingMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WithholdingMetric item = WithholdingMetrics.newWithholdingMetric("code-196", "name-983");
        WithholdingMetricView view = WithholdingMetricViews.toWithholdingMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WithholdingMetricViews.toWithholdingMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
