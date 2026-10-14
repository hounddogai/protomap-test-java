package com.acme.finance.spendctl.purchasecard.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PurchaseCardLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PurchaseCardLedger item = PurchaseCardLedgers.newPurchaseCardLedger("code-600", "name-234");
        PurchaseCardLedgerView view = PurchaseCardLedgerViews.toPurchaseCardLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PurchaseCardLedgerViews.toPurchaseCardLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
