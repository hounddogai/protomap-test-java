package com.acme.finance.spendctl.vendorspend.spendvariance;

public final class PrimaryVendorSpendBudgets {
    private PrimaryVendorSpendBudgets() {}

    /** Starts a primary vendor spend budget in status proposed. */
    public static PrimaryVendorSpendBudget newPrimaryVendorSpendBudget(String code, String name) {
        return new PrimaryVendorSpendBudget(
                code,
                name,
                0.0,
                0.0,
                0,
                0.0,
                0,
                0,
                "",
                PrimaryVendorSpendBudgetStatus.PROPOSED);
    }
}
