package com.acme.finance.cashmgmt.sweep.policy;

public final class PrimarySweepPolicies {
    private PrimarySweepPolicies() {}

    /** Starts a primary sweep policy in status requested. */
    public static PrimarySweepPolicy newPrimarySweepPolicy(String code, String label) {
        return new PrimarySweepPolicy(
                code,
                label,
                "",
                0.0,
                false,
                0.0,
                0,
                0.0,
                "",
                "",
                PrimarySweepPolicyStatus.REQUESTED);
    }
}
