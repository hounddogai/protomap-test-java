package com.acme.finance.leasing.rightofuse.userollup;

/** One step of the right of use score calculation. */
public interface RightOfUseScoreAdjuster {
    String describe();

    double adjust(RightOfUseScore item, double value);
}
