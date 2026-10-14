package com.acme.finance.closeops.reconciliation.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReconciliationTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReconciliationTier item = ReconciliationTiers.newReconciliationTier("code-6", "name-116");
        ReconciliationTierView view = ReconciliationTierViews.toReconciliationTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReconciliationTierViews.toReconciliationTierViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
