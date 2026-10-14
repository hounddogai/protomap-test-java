package com.acme.finance.leasing.rightofuse.userollup;

/** One step of the manual right of use rollup calculation. */
public interface ManualRightOfUseRollupAdjuster {
    String describe();

    double adjust(ManualRightOfUseRollup item, double value);
}
