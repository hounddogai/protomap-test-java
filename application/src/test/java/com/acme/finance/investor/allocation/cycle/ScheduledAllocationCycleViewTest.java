package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledAllocationCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledAllocationCycle item = ScheduledAllocationCycles.newScheduledAllocationCycle("code-703", "name-540");
        ScheduledAllocationCycleView view = ScheduledAllocationCycleViews.toScheduledAllocationCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledAllocationCycleViews.toScheduledAllocationCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
