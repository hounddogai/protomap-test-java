package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DeferralSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DeferralSlot item = DeferralSlots.newDeferralSlot("code-982", "title-709");
        DeferralSlotView view = DeferralSlotViews.toDeferralSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DeferralSlotViews.toDeferralSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
