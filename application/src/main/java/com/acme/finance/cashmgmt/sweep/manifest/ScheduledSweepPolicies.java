package com.acme.finance.cashmgmt.sweep.manifest;

public final class ScheduledSweepPolicies {
    private ScheduledSweepPolicies() {}

    /** Starts a scheduled sweep policy in status created. */
    public static ScheduledSweepPolicy newScheduledSweepPolicy(String code, String label) {
        return new ScheduledSweepPolicy(code, label, false, 0, 0.0, ScheduledSweepPolicyStatus.CREATED);
    }
}
