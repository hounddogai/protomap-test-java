package com.acme.finance.taxops.withholding.withholdingrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WithholdingSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WithholdingSnapshot item = WithholdingSnapshots.newWithholdingSnapshot("code-167", "title-79");
        WithholdingSnapshotView view = WithholdingSnapshotViews.toWithholdingSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WithholdingSnapshotViews.toWithholdingSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
