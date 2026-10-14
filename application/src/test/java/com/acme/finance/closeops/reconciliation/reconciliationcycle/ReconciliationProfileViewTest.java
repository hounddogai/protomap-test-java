package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReconciliationProfileViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReconciliationProfile item = ReconciliationProfiles.newReconciliationProfile("code-643", "label-621");
        ReconciliationProfileView view = ReconciliationProfileViews.toReconciliationProfileView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReconciliationProfileViews.toReconciliationProfileViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
