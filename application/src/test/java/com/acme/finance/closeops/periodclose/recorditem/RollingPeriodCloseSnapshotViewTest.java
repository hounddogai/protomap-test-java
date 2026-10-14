package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingPeriodCloseSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingPeriodCloseSnapshot item = RollingPeriodCloseSnapshots.newRollingPeriodCloseSnapshot("code-765", "title-651");
        RollingPeriodCloseSnapshotView view = RollingPeriodCloseSnapshotViews.toRollingPeriodCloseSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingPeriodCloseSnapshotViews.toRollingPeriodCloseSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
