package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CapitalCallMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CapitalCallMetric item = CapitalCallMetrics.newCapitalCallMetric("code-705", "label-9");
        CapitalCallMetricView view = CapitalCallMetricViews.toCapitalCallMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CapitalCallMetricViews.toCapitalCallMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
