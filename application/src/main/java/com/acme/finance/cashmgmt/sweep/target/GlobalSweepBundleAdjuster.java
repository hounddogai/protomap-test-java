package com.acme.finance.cashmgmt.sweep.target;

/** One step of the global sweep bundle calculation. */
public interface GlobalSweepBundleAdjuster {
    String describe();

    double adjust(GlobalSweepBundle item, double value);
}
