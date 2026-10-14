package com.acme.finance.investor.capitalcall.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveCapitalCallMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveCapitalCallMetric item = AdaptiveCapitalCallMetrics.newAdaptiveCapitalCallMetric("code-353", "title-325");
        AdaptiveCapitalCallMetricView view = AdaptiveCapitalCallMetricViews.toAdaptiveCapitalCallMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveCapitalCallMetricViews.toAdaptiveCapitalCallMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
