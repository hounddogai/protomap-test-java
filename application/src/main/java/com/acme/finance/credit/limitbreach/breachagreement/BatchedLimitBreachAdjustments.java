package com.acme.finance.credit.limitbreach.breachagreement;

public final class BatchedLimitBreachAdjustments {
    private BatchedLimitBreachAdjustments() {}

    /** Starts a batched limit breach adjustment in status idle. */
    public static BatchedLimitBreachAdjustment newBatchedLimitBreachAdjustment(String code, String title) {
        return new BatchedLimitBreachAdjustment(code, title, 0, false, 0, BatchedLimitBreachAdjustmentStatus.IDLE);
    }
}
