package com.acme.finance.revrec.performanceobligation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PerformanceObligationAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PerformanceObligationAllocation item = PerformanceObligationAllocations.newPerformanceObligationAllocation("code-230", "name-769");
        PerformanceObligationAllocationView view = PerformanceObligationAllocationViews.toPerformanceObligationAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PerformanceObligationAllocationViews.toPerformanceObligationAllocationViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
