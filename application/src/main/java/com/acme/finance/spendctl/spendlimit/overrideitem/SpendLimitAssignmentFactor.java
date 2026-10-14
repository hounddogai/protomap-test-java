package com.acme.finance.spendctl.spendlimit.overrideitem;

/** One step of the spend limit assignment calculation. */
public interface SpendLimitAssignmentFactor {
    String describe();

    double adjust(SpendLimitAssignment item, double value);
}
