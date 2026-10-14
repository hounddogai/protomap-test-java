package com.acme.finance.leasing.amortization.amortizationsummary;

public final class SeasonalAmortizationBudgets {
    private SeasonalAmortizationBudgets() {}

    /** Starts a seasonal amortization budget in status draft. */
    public static SeasonalAmortizationBudget newSeasonalAmortizationBudget(String code, String title) {
        return new SeasonalAmortizationBudget(code, title, 0.0, "", 0, "", "", SeasonalAmortizationBudgetStatus.DRAFT);
    }
}
