package com.acme.finance.taxops.filing.audit;

public final class FilingPlans {
    private FilingPlans() {}

    /** Starts a filing plan in status open. */
    public static FilingPlan newFilingPlan(String code, String label) {
        return new FilingPlan(code, label, 0.0, 0, "", 0.0, 0.0, 0, 0.0, FilingPlanStatus.OPEN);
    }
}
