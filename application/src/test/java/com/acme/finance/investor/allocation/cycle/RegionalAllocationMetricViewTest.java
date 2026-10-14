package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalAllocationMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalAllocationMetric item = RegionalAllocationMetrics.newRegionalAllocationMetric("code-738", "title-418");
        RegionalAllocationMetricView view = RegionalAllocationMetricViews.toRegionalAllocationMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalAllocationMetricViews.toRegionalAllocationMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
