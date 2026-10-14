package com.acme.finance.revrec.schedule.metric;

public final class WeightedSchedulePlans {
    private WeightedSchedulePlans() {}

    /** Starts a weighted schedule plan in status draft. */
    public static WeightedSchedulePlan newWeightedSchedulePlan(String code, String title) {
        return new WeightedSchedulePlan(code, title, "", "", false, "", 0.0, "", WeightedSchedulePlanStatus.DRAFT);
    }
}
