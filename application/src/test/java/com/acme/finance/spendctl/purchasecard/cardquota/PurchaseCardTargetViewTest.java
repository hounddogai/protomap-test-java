package com.acme.finance.spendctl.purchasecard.cardquota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PurchaseCardTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PurchaseCardTarget item = PurchaseCardTargets.newPurchaseCardTarget("code-350", "title-598");
        PurchaseCardTargetView view = PurchaseCardTargetViews.toPurchaseCardTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PurchaseCardTargetViews.toPurchaseCardTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
