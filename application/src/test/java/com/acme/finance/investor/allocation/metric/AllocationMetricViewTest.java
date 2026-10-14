package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationMetric item = AllocationMetrics.newAllocationMetric("code-614", "name-991");
        AllocationMetricView view = AllocationMetricViews.toAllocationMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationMetricViews.toAllocationMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
