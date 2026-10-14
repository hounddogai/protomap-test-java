package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationTarget item = AllocationTargets.newAllocationTarget("code-142", "label-171");
        AllocationTargetView view = AllocationTargetViews.toAllocationTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationTargetViews.toAllocationTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
