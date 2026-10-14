package com.acme.finance.closeops.reconciliation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReconciliationBudgetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReconciliationBudget item = ReconciliationBudgets.newReconciliationBudget("code-162", "title-209");
        ReconciliationBudgetView view = ReconciliationBudgetViews.toReconciliationBudgetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReconciliationBudgetViews.toReconciliationBudgetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
