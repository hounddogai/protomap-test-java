package com.acme.finance.regreport.validation.proposal;

public final class ScheduledValidationPlans {
    private ScheduledValidationPlans() {}

    /** Starts a scheduled validation plan in status proposed. */
    public static ScheduledValidationPlan newScheduledValidationPlan(String code, String name) {
        return new ScheduledValidationPlan(code, name, 0, "", 0, "", "", 0, 0, ScheduledValidationPlanStatus.PROPOSED);
    }
}
