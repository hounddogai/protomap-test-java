package com.acme.finance.closeops.elimination.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingEliminationSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingEliminationSlot item = PendingEliminationSlots.newPendingEliminationSlot("code-508", "label-201");
        PendingEliminationSlotView view = PendingEliminationSlotViews.toPendingEliminationSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingEliminationSlotViews.toPendingEliminationSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
