package com.acme.finance.cashmgmt.pool.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptivePoolSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptivePoolSlot item = AdaptivePoolSlots.newAdaptivePoolSlot("code-280", "name-81");
        AdaptivePoolSlotView view = AdaptivePoolSlotViews.toAdaptivePoolSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptivePoolSlotViews.toAdaptivePoolSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
