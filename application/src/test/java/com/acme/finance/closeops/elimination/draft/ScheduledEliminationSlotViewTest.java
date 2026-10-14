package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledEliminationSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledEliminationSlot item = ScheduledEliminationSlots.newScheduledEliminationSlot("code-304", "label-165");
        ScheduledEliminationSlotView view = ScheduledEliminationSlotViews.toScheduledEliminationSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledEliminationSlotViews.toScheduledEliminationSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
