package com.acme.finance.spendctl.purchasecard.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryPurchaseCardSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryPurchaseCardSnapshot item = PrimaryPurchaseCardSnapshots.newPrimaryPurchaseCardSnapshot("code-462", "name-265");
        PrimaryPurchaseCardSnapshotView view = PrimaryPurchaseCardSnapshotViews.toPrimaryPurchaseCardSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryPurchaseCardSnapshotViews.toPrimaryPurchaseCardSnapshotViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
