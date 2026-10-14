package com.acme.finance.credit.covenant.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CovenantMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CovenantMetric item = CovenantMetrics.newCovenantMetric("code-78", "name-580");
        CovenantMetricView view = CovenantMetricViews.toCovenantMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CovenantMetricViews.toCovenantMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
