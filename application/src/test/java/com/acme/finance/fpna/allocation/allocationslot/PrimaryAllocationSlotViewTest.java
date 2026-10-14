package com.acme.finance.fpna.allocation.allocationslot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryAllocationSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryAllocationSlot item = PrimaryAllocationSlots.newPrimaryAllocationSlot("code-301", "title-292");
        PrimaryAllocationSlotView view = PrimaryAllocationSlotViews.toPrimaryAllocationSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryAllocationSlotViews.toPrimaryAllocationSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
