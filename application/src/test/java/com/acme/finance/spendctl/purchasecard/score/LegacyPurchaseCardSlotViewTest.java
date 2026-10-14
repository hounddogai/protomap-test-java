package com.acme.finance.spendctl.purchasecard.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyPurchaseCardSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyPurchaseCardSlot item = LegacyPurchaseCardSlots.newLegacyPurchaseCardSlot("code-667", "label-328");
        LegacyPurchaseCardSlotView view = LegacyPurchaseCardSlotViews.toLegacyPurchaseCardSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyPurchaseCardSlotViews.toLegacyPurchaseCardSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
