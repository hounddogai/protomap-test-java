package com.acme.finance.spendctl.vendorspend.spendvariance;

/** One step of the primary vendor spend budget calculation. */
public interface PrimaryVendorSpendBudgetModifier {
    String describe();

    double adjust(PrimaryVendorSpendBudget item, double value);
}
