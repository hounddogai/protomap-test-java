package com.acme.finance.fpna.planversion.profile;

public final class PendingPlanVersionBudgets {
    private PendingPlanVersionBudgets() {}

    /** Starts a pending plan version budget in status idle. */
    public static PendingPlanVersionBudget newPendingPlanVersionBudget(String code, String title) {
        return new PendingPlanVersionBudget(
                code,
                title,
                "",
                0,
                "",
                "",
                0.0,
                0,
                "",
                0.0,
                "",
                PendingPlanVersionBudgetStatus.IDLE);
    }
}
