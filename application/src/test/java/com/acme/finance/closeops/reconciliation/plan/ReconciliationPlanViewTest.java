package com.acme.finance.closeops.reconciliation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReconciliationPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReconciliationPlan item = ReconciliationPlans.newReconciliationPlan("code-842", "name-297");
        ReconciliationPlanView view = ReconciliationPlanViews.toReconciliationPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReconciliationPlanViews.toReconciliationPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
