package com.acme.finance.cashmgmt.sweep.policy;

public final class SweepPolicies {
    private SweepPolicies() {}

    /** Starts a sweep policy in status draft. */
    public static SweepPolicy newSweepPolicy(String code, String label) {
        return new SweepPolicy(code, label, "", 0, "", 0, 0, 0.0, SweepPolicyStatus.DRAFT);
    }
}
