package com.acme.finance.investor.allocation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationTier item = AllocationTiers.newAllocationTier("code-827", "label-63");
        AllocationTierView view = AllocationTierViews.toAllocationTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationTierViews.toAllocationTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
