package com.acme.finance.cashmgmt.sweep.sweeppolicy;

public final class LenientSweepPolicies {
    private LenientSweepPolicies() {}

    /** Starts a lenient sweep policy in status new. */
    public static LenientSweepPolicy newLenientSweepPolicy(String code, String title) {
        return new LenientSweepPolicy(code, title, "", false, "", 0.0, LenientSweepPolicyStatus.NEW);
    }
}
