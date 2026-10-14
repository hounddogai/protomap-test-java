package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DeferralSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DeferralSnapshot item = DeferralSnapshots.newDeferralSnapshot("code-859", "title-383");
        DeferralSnapshotView view = DeferralSnapshotViews.toDeferralSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DeferralSnapshotViews.toDeferralSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
