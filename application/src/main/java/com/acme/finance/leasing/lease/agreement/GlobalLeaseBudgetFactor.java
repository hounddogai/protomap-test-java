package com.acme.finance.leasing.lease.agreement;

/** One step of the global lease budget calculation. */
public interface GlobalLeaseBudgetFactor {
    String describe();

    double adjust(GlobalLeaseBudget item, double value);
}
