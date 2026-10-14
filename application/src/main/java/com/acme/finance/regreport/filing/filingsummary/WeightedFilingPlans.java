package com.acme.finance.regreport.filing.filingsummary;

public final class WeightedFilingPlans {
    private WeightedFilingPlans() {}

    /** Starts a weighted filing plan in status new. */
    public static WeightedFilingPlan newWeightedFilingPlan(String code, String title) {
        return new WeightedFilingPlan(code, title, "", 0, "", 0.0, 0.0, false, "", "", WeightedFilingPlanStatus.NEW);
    }
}
