package com.acme.finance.fpna.variance.baseline;

public final class ManualVarianceBudgets {
    private ManualVarianceBudgets() {}

    /** Starts a manual variance budget in status proposed. */
    public static ManualVarianceBudget newManualVarianceBudget(String code, String label) {
        return new ManualVarianceBudget(code, label, "", "", 0.0, "", 0.0, 0, 0, ManualVarianceBudgetStatus.PROPOSED);
    }
}
