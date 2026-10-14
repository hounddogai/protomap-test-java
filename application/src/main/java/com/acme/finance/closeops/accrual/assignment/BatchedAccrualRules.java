package com.acme.finance.closeops.accrual.assignment;

public final class BatchedAccrualRules {
    private BatchedAccrualRules() {}

    /** Starts a batched accrual rule in status planned. */
    public static BatchedAccrualRule newBatchedAccrualRule(String code, String name) {
        return new BatchedAccrualRule(code, name, false, "", "", 0, 0, "", 0, BatchedAccrualRuleStatus.PLANNED);
    }
}
