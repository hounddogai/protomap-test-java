package com.acme.finance.investor.fund.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingFundSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingFundSnapshot item = RollingFundSnapshots.newRollingFundSnapshot("code-292", "name-382");
        RollingFundSnapshotView view = RollingFundSnapshotViews.toRollingFundSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingFundSnapshotViews.toRollingFundSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
