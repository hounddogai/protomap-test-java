package com.acme.finance.investor.fund.fundsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictFundSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictFundSnapshot item = StrictFundSnapshots.newStrictFundSnapshot("code-86", "title-863");
        StrictFundSnapshotView view = StrictFundSnapshotViews.toStrictFundSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictFundSnapshotViews.toStrictFundSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
