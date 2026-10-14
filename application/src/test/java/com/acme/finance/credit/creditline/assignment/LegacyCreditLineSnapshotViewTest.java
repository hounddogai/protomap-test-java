package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyCreditLineSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyCreditLineSnapshot item = LegacyCreditLineSnapshots.newLegacyCreditLineSnapshot("code-838", "label-138");
        LegacyCreditLineSnapshotView view = LegacyCreditLineSnapshotViews.toLegacyCreditLineSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyCreditLineSnapshotViews.toLegacyCreditLineSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
