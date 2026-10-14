package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PurchaseCardSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PurchaseCardSlot item = PurchaseCardSlots.newPurchaseCardSlot("code-579", "title-616");
        PurchaseCardSlotView view = PurchaseCardSlotViews.toPurchaseCardSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PurchaseCardSlotViews.toPurchaseCardSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
