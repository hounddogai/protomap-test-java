package com.acme.finance.spendctl.purchasecard.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackPurchaseCardSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackPurchaseCardSnapshot item = FallbackPurchaseCardSnapshots.newFallbackPurchaseCardSnapshot("code-394", "label-153");
        FallbackPurchaseCardSnapshotView view = FallbackPurchaseCardSnapshotViews.toFallbackPurchaseCardSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackPurchaseCardSnapshotViews.toFallbackPurchaseCardSnapshotViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
