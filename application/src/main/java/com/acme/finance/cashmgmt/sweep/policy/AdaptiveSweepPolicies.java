package com.acme.finance.cashmgmt.sweep.policy;

public final class AdaptiveSweepPolicies {
    private AdaptiveSweepPolicies() {}

    /** Starts a adaptive sweep policy in status proposed. */
    public static AdaptiveSweepPolicy newAdaptiveSweepPolicy(String code, String label) {
        return new AdaptiveSweepPolicy(code, label, 0.0, 0, "", 0, 0, AdaptiveSweepPolicyStatus.PROPOSED);
    }
}
