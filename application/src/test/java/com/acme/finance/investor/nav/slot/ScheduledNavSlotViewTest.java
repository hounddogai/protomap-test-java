package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledNavSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledNavSlot item = ScheduledNavSlots.newScheduledNavSlot("code-178", "label-581");
        ScheduledNavSlotView view = ScheduledNavSlotViews.toScheduledNavSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledNavSlotViews.toScheduledNavSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
