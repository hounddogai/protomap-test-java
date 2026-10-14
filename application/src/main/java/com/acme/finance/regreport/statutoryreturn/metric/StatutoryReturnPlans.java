package com.acme.finance.regreport.statutoryreturn.metric;

public final class StatutoryReturnPlans {
    private StatutoryReturnPlans() {}

    /** Starts a statutory return plan in status requested. */
    public static StatutoryReturnPlan newStatutoryReturnPlan(String code, String label) {
        return new StatutoryReturnPlan(
                code,
                label,
                0,
                "",
                "",
                0.0,
                "",
                "",
                "",
                0.0,
                StatutoryReturnPlanStatus.REQUESTED);
    }
}
