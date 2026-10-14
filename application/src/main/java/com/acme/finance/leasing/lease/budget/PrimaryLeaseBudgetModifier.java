package com.acme.finance.leasing.lease.budget;

/** One step of the primary lease budget calculation. */
public interface PrimaryLeaseBudgetModifier {
    String describe();

    double adjust(PrimaryLeaseBudget item, double value);
}
