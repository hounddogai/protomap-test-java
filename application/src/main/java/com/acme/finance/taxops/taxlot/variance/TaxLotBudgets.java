package com.acme.finance.taxops.taxlot.variance;

public final class TaxLotBudgets {
    private TaxLotBudgets() {}

    /** Starts a tax lot budget in status new. */
    public static TaxLotBudget newTaxLotBudget(String code, String title) {
        return new TaxLotBudget(code, title, "", "", 0, false, 0.0, TaxLotBudgetStatus.NEW);
    }
}
