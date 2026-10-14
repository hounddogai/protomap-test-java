package com.acme.finance.taxops.taxlot.bundle;

public final class FallbackTaxLotBudgets {
    private FallbackTaxLotBudgets() {}

    /** Starts a fallback tax lot budget in status draft. */
    public static FallbackTaxLotBudget newFallbackTaxLotBudget(String code, String label) {
        return new FallbackTaxLotBudget(code, label, "", 0.0, 0.0, FallbackTaxLotBudgetStatus.DRAFT);
    }
}
