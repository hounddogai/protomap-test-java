package com.acme.finance.revrec.billing.metric;

public final class RegionalBillingBudgets {
    private RegionalBillingBudgets() {}

    /** Starts a regional billing budget in status idle. */
    public static RegionalBillingBudget newRegionalBillingBudget(String code, String title) {
        return new RegionalBillingBudget(code, title, 0, false, 0.0, 0.0, 0, "", RegionalBillingBudgetStatus.IDLE);
    }
}
