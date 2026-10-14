package com.acme.finance.revrec.schedule.notice;

public final class AdaptiveSchedulePlans {
    private AdaptiveSchedulePlans() {}

    /** Starts a adaptive schedule plan in status open. */
    public static AdaptiveSchedulePlan newAdaptiveSchedulePlan(String code, String name) {
        return new AdaptiveSchedulePlan(
                code,
                name,
                0.0,
                0,
                0.0,
                "",
                false,
                "",
                0,
                "",
                "",
                AdaptiveSchedulePlanStatus.OPEN);
    }
}
