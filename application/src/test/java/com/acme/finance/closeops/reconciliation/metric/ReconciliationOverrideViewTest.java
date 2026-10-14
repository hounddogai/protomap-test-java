package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReconciliationOverrideViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReconciliationOverride item = ReconciliationOverrides.newReconciliationOverride("code-875", "label-608");
        ReconciliationOverrideView view = ReconciliationOverrideViews.toReconciliationOverrideView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReconciliationOverrideViews.toReconciliationOverrideViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
