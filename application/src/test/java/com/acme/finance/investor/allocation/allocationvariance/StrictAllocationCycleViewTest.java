package com.acme.finance.investor.allocation.allocationvariance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictAllocationCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictAllocationCycle item = StrictAllocationCycles.newStrictAllocationCycle("code-401", "label-613");
        StrictAllocationCycleView view = StrictAllocationCycleViews.toStrictAllocationCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictAllocationCycleViews.toStrictAllocationCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
