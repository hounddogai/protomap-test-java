package com.acme.finance.regreport.filing.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalFilingSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalFilingSnapshot item = GlobalFilingSnapshots.newGlobalFilingSnapshot("code-106", "title-173");
        GlobalFilingSnapshotView view = GlobalFilingSnapshotViews.toGlobalFilingSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalFilingSnapshotViews.toGlobalFilingSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
