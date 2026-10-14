package com.acme.finance.leasing.rightofuse.tier;

/** One step of the right of use request calculation. */
public interface RightOfUseRequestAdjuster {
    String describe();

    double adjust(RightOfUseRequest item, double value);
}
