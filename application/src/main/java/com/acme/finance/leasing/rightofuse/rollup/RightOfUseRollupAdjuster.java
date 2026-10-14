package com.acme.finance.leasing.rightofuse.rollup;

/** One step of the right of use rollup calculation. */
public interface RightOfUseRollupAdjuster {
    String describe();

    double adjust(RightOfUseRollup item, double value);
}
