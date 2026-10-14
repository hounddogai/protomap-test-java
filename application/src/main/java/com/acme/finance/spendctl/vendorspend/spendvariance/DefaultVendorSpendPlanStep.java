package com.acme.finance.spendctl.vendorspend.spendvariance;

/** One step of the default vendor spend plan calculation. */
public interface DefaultVendorSpendPlanStep {
    String describe();

    double adjust(DefaultVendorSpendPlan item, double value);
}
