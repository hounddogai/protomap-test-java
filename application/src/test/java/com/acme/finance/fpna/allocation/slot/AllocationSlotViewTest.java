package com.acme.finance.fpna.allocation.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationSlot item = AllocationSlots.newAllocationSlot("code-7", "name-686");
        AllocationSlotView view = AllocationSlotViews.toAllocationSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationSlotViews.toAllocationSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
