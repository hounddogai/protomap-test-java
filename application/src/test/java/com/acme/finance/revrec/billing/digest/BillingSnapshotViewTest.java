package com.acme.finance.revrec.billing.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BillingSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BillingSnapshot item = BillingSnapshots.newBillingSnapshot("code-112", "label-233");
        BillingSnapshotView view = BillingSnapshotViews.toBillingSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BillingSnapshotViews.toBillingSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
