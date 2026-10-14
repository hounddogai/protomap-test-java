package com.acme.finance.cashmgmt.cashposition.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalCashPositionSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalCashPositionSnapshot item = GlobalCashPositionSnapshots.newGlobalCashPositionSnapshot("code-938", "name-934");
        GlobalCashPositionSnapshotView view = GlobalCashPositionSnapshotViews.toGlobalCashPositionSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalCashPositionSnapshotViews.toGlobalCashPositionSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
