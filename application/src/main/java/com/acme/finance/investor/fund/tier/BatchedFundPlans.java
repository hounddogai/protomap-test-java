package com.acme.finance.investor.fund.tier;

public final class BatchedFundPlans {
    private BatchedFundPlans() {}

    /** Starts a batched fund plan in status created. */
    public static BatchedFundPlan newBatchedFundPlan(String code, String label) {
        return new BatchedFundPlan(code, label, 0.0, 0, 0.0, BatchedFundPlanStatus.CREATED);
    }
}
