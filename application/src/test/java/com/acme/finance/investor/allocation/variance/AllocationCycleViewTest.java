package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationCycle item = AllocationCycles.newAllocationCycle("code-937", "title-156");
        AllocationCycleView view = AllocationCycleViews.toAllocationCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationCycleViews.toAllocationCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
