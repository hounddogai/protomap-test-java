package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

public final class BatchedReconciliationPlans {
    private BatchedReconciliationPlans() {}

    /** Starts a batched reconciliation plan in status idle. */
    public static BatchedReconciliationPlan newBatchedReconciliationPlan(String code, String title) {
        return new BatchedReconciliationPlan(code, title, 0, "", "", BatchedReconciliationPlanStatus.IDLE);
    }
}
