package com.acme.finance.leasing.amortization.amortizationrule;

public final class LegacyAmortizationBudgets {
    private LegacyAmortizationBudgets() {}

    /** Starts a legacy amortization budget in status idle. */
    public static LegacyAmortizationBudget newLegacyAmortizationBudget(String code, String title) {
        return new LegacyAmortizationBudget(code, title, "", 0, 0.0, LegacyAmortizationBudgetStatus.IDLE);
    }
}
