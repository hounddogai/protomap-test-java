package com.acme.finance.regreport.validation.validationtemplate;

public final class WeightedValidationPlans {
    private WeightedValidationPlans() {}

    /** Starts a weighted validation plan in status idle. */
    public static WeightedValidationPlan newWeightedValidationPlan(String code, String label) {
        return new WeightedValidationPlan(code, label, 0.0, 0, 0.0, WeightedValidationPlanStatus.IDLE);
    }
}
