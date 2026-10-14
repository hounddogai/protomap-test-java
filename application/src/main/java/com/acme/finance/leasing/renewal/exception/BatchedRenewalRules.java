package com.acme.finance.leasing.renewal.exception;

public final class BatchedRenewalRules {
    private BatchedRenewalRules() {}

    /** Starts a batched renewal rule in status requested. */
    public static BatchedRenewalRule newBatchedRenewalRule(String code, String name) {
        return new BatchedRenewalRule(code, name, "", "", 0, 0.0, "", BatchedRenewalRuleStatus.REQUESTED);
    }
}
