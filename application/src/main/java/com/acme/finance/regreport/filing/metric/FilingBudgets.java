package com.acme.finance.regreport.filing.metric;

public final class FilingBudgets {
    private FilingBudgets() {}

    /** Starts a filing budget in status draft. */
    public static FilingBudget newFilingBudget(String code, String title) {
        return new FilingBudget(code, title, 0.0, "", 0.0, FilingBudgetStatus.DRAFT);
    }
}
