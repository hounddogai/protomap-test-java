package com.acme.finance.investor.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationEstimateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationEstimate item = AllocationEstimates.newAllocationEstimate("code-578", "name-545");
        AllocationEstimateView view = AllocationEstimateViews.toAllocationEstimateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationEstimateViews.toAllocationEstimateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
