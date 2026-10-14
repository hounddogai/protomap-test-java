package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PurchaseCardManifestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PurchaseCardManifest item = PurchaseCardManifests.newPurchaseCardManifest("code-832", "label-486");
        PurchaseCardManifestView view = PurchaseCardManifestViews.toPurchaseCardManifestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PurchaseCardManifestViews.toPurchaseCardManifestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
