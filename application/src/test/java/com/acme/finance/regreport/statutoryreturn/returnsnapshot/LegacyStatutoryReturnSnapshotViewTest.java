package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyStatutoryReturnSnapshot item = LegacyStatutoryReturnSnapshots.newLegacyStatutoryReturnSnapshot("code-449", "label-970");
        LegacyStatutoryReturnSnapshotView view = LegacyStatutoryReturnSnapshotViews.toLegacyStatutoryReturnSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyStatutoryReturnSnapshotViews.toLegacyStatutoryReturnSnapshotViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
