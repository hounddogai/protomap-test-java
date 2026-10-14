package com.acme.finance.credit.limitbreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LimitBreachMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LimitBreachMetric item = LimitBreachMetrics.newLimitBreachMetric("code-714", "name-890");
        LimitBreachMetricView view = LimitBreachMetricViews.toLimitBreachMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LimitBreachMetricViews.toLimitBreachMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
