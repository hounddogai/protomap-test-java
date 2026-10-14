package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReconciliationAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReconciliationAdjustment item = ReconciliationAdjustments.newReconciliationAdjustment("code-851", "title-635");
        ReconciliationAdjustmentView view = ReconciliationAdjustmentViews.toReconciliationAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReconciliationAdjustmentViews.toReconciliationAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
