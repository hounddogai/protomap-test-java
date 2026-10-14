package com.acme.finance.fpna.planversion.allocation;

public final class ManualPlanVersionBudgets {
    private ManualPlanVersionBudgets() {}

    /** Starts a manual plan version budget in status proposed. */
    public static ManualPlanVersionBudget newManualPlanVersionBudget(String code, String title) {
        return new ManualPlanVersionBudget(code, title, false, "", "", "", 0, ManualPlanVersionBudgetStatus.PROPOSED);
    }
}
