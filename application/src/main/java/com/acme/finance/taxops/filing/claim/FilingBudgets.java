package com.acme.finance.taxops.filing.claim;

public final class FilingBudgets {
    private FilingBudgets() {}

    /** Starts a filing budget in status requested. */
    public static FilingBudget newFilingBudget(String code, String label) {
        return new FilingBudget(code, label, 0, 0.0, 0.0, 0, false, false, FilingBudgetStatus.REQUESTED);
    }
}
