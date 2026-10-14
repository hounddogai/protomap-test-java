package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedReconciliationPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedReconciliationPlan item = BatchedReconciliationPlans.newBatchedReconciliationPlan("code-554", "title-225");
        BatchedReconciliationPlanView view = BatchedReconciliationPlanViews.toBatchedReconciliationPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedReconciliationPlanViews.toBatchedReconciliationPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
