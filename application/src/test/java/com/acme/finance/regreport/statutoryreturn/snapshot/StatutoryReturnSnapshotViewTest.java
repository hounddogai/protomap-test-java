package com.acme.finance.regreport.statutoryreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StatutoryReturnSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StatutoryReturnSnapshot item = StatutoryReturnSnapshots.newStatutoryReturnSnapshot("code-634", "label-949");
        StatutoryReturnSnapshotView view = StatutoryReturnSnapshotViews.toStatutoryReturnSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StatutoryReturnSnapshotViews.toStatutoryReturnSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
