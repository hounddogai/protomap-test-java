package com.acme.finance.revrec.schedule.rule;

public final class AdaptiveSchedulePolicies {
    private AdaptiveSchedulePolicies() {}

    /** Starts a adaptive schedule policy in status draft. */
    public static AdaptiveSchedulePolicy newAdaptiveSchedulePolicy(String code, String label) {
        return new AdaptiveSchedulePolicy(code, label, false, "", 0.0, 0, "", AdaptiveSchedulePolicyStatus.DRAFT);
    }
}
