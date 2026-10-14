package com.acme.finance.leasing.rightofuse.preference;

/** One step of the fallback right of use budget calculation. */
public interface FallbackRightOfUseBudgetStep {
    String describe();

    double adjust(FallbackRightOfUseBudget item, double value);
}
