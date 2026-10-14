package com.acme.finance.investor.allocation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationAdjustment item = AllocationAdjustments.newAllocationAdjustment("code-146", "label-38");
        AllocationAdjustmentView view = AllocationAdjustmentViews.toAllocationAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationAdjustmentViews.toAllocationAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
