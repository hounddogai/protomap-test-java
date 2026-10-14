package com.acme.finance.spendctl.policybreach.batch;

public final class PolicyBreachBatches {
    private PolicyBreachBatches() {}

    /** Starts a policy breach batch in status created. */
    public static PolicyBreachBatch newPolicyBreachBatch(String code, String name) {
        return new PolicyBreachBatch(code, name, 0.0, 0.0, "", 0, 0.0, 0, 0.0, "", PolicyBreachBatchStatus.CREATED);
    }
}
