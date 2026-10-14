package com.acme.finance.revrec.deferral.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TieredDeferralSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TieredDeferralSnapshot item = TieredDeferralSnapshots.newTieredDeferralSnapshot("code-415", "name-203");
        TieredDeferralSnapshotView view = TieredDeferralSnapshotViews.toTieredDeferralSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TieredDeferralSnapshotViews.toTieredDeferralSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
