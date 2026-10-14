package com.acme.finance.spendctl.purchasecard.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PurchaseCardAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PurchaseCardAdjustment item = PurchaseCardAdjustments.newPurchaseCardAdjustment("code-476", "name-97");
        PurchaseCardAdjustmentView view = PurchaseCardAdjustmentViews.toPurchaseCardAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PurchaseCardAdjustmentViews.toPurchaseCardAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
