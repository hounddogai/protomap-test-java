package com.acme.finance.cashmgmt.sweep.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SweepAllocationViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SweepAllocation item = SweepAllocations.newSweepAllocation("code-903", "title-890");
        SweepAllocationView view = SweepAllocationViews.toSweepAllocationView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SweepAllocationViews.toSweepAllocationViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
