package com.acme.finance.taxops.taxreturn.profile;

public final class TaxReturnBudgets {
    private TaxReturnBudgets() {}

    /** Starts a tax return budget in status planned. */
    public static TaxReturnBudget newTaxReturnBudget(String code, String title) {
        return new TaxReturnBudget(code, title, false, 0, 0.0, "", 0.0, "", "", TaxReturnBudgetStatus.PLANNED);
    }
}
