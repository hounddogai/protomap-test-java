package com.acme.finance.credit.creditline.lineplan;

public final class BatchedCreditLinePlans {
    private BatchedCreditLinePlans() {}

    /** Starts a batched credit line plan in status open. */
    public static BatchedCreditLinePlan newBatchedCreditLinePlan(String code, String title) {
        return new BatchedCreditLinePlan(code, title, 0.0, "", 0.0, 0.0, BatchedCreditLinePlanStatus.OPEN);
    }
}
