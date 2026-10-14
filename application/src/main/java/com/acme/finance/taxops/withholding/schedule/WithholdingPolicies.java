package com.acme.finance.taxops.withholding.schedule;

public final class WithholdingPolicies {
    private WithholdingPolicies() {}

    /** Starts a withholding policy in status new. */
    public static WithholdingPolicy newWithholdingPolicy(String code, String label) {
        return new WithholdingPolicy(code, label, 0.0, "", "", 0.0, 0, "", WithholdingPolicyStatus.NEW);
    }
}
