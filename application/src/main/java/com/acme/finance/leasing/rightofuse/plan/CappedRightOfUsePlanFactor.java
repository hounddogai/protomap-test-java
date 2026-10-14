package com.acme.finance.leasing.rightofuse.plan;

/** One step of the capped right of use plan calculation. */
public interface CappedRightOfUsePlanFactor {
    String describe();

    double adjust(CappedRightOfUsePlan item, double value);
}
