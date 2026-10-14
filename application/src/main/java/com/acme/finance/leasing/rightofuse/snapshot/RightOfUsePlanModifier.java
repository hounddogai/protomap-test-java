package com.acme.finance.leasing.rightofuse.snapshot;

/** One step of the right of use plan calculation. */
public interface RightOfUsePlanModifier {
    String describe();

    double adjust(RightOfUsePlan item, double value);
}
