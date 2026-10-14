package com.acme.finance.leasing.rightofuse.metric;

/** One step of the right of use bundle calculation. */
public interface RightOfUseBundleAdjuster {
    String describe();

    double adjust(RightOfUseBundle item, double value);
}
