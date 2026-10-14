package com.acme.finance.revrec.standaloneprice.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StandalonePriceSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StandalonePriceSlot item = StandalonePriceSlots.newStandalonePriceSlot("code-892", "name-401");
        StandalonePriceSlotView view = StandalonePriceSlotViews.toStandalonePriceSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StandalonePriceSlotViews.toStandalonePriceSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
