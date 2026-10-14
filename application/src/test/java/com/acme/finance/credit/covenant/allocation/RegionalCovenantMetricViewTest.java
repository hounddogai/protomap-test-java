package com.acme.finance.credit.covenant.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalCovenantMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalCovenantMetric item = RegionalCovenantMetrics.newRegionalCovenantMetric("code-947", "title-696");
        RegionalCovenantMetricView view = RegionalCovenantMetricViews.toRegionalCovenantMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalCovenantMetricViews.toRegionalCovenantMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
