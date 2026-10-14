package com.acme.finance.spendctl.purchasecard.cardtier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PurchaseCardDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PurchaseCardDigest item = PurchaseCardDigests.newPurchaseCardDigest("code-892", "name-168");
        PurchaseCardDigestView view = PurchaseCardDigestViews.toPurchaseCardDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PurchaseCardDigestViews.toPurchaseCardDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
