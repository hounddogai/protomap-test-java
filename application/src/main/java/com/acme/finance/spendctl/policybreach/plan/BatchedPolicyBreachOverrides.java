package com.acme.finance.spendctl.policybreach.plan;

public final class BatchedPolicyBreachOverrides {
    private BatchedPolicyBreachOverrides() {}

    /** Starts a batched policy breach override in status idle. */
    public static BatchedPolicyBreachOverride newBatchedPolicyBreachOverride(String code, String title) {
        return new BatchedPolicyBreachOverride(
                code,
                title,
                0.0,
                0.0,
                0.0,
                0,
                0,
                false,
                "",
                BatchedPolicyBreachOverrideStatus.IDLE);
    }
}
