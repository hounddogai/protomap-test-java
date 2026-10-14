package com.acme.finance.credit.creditline.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CreditLineSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CreditLineSnapshot item = CreditLineSnapshots.newCreditLineSnapshot("code-355", "name-960");
        CreditLineSnapshotView view = CreditLineSnapshotViews.toCreditLineSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CreditLineSnapshotViews.toCreditLineSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
