package com.acme.finance.leasing.rightofuse.budget;

/** One step of the tiered right of use budget calculation. */
public interface TieredRightOfUseBudgetFactor {
    String describe();

    double adjust(TieredRightOfUseBudget item, double value);
}
