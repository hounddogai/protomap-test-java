package com.acme.finance.spendctl.vendorspend.budget;

public final class VendorSpendBudgets {
    private VendorSpendBudgets() {}

    /** Starts a vendor spend budget in status created. */
    public static VendorSpendBudget newVendorSpendBudget(String code, String label) {
        return new VendorSpendBudget(code, label, 0.0, "", 0, 0, 0.0, VendorSpendBudgetStatus.CREATED);
    }
}
