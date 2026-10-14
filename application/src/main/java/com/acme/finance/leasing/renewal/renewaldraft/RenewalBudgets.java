package com.acme.finance.leasing.renewal.renewaldraft;

public final class RenewalBudgets {
    private RenewalBudgets() {}

    /** Starts a renewal budget in status planned. */
    public static RenewalBudget newRenewalBudget(String code, String title) {
        return new RenewalBudget(code, title, 0.0, "", 0.0, "", 0, "", "", "", 0.0, RenewalBudgetStatus.PLANNED);
    }
}
