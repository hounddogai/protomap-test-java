package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingSweepAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingSweepAllocation item = RollingSweepAllocations.newRollingSweepAllocation("code-186", "title-618");
        RollingSweepAllocationView view = RollingSweepAllocationViews.toRollingSweepAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingSweepAllocationViews.toRollingSweepAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
