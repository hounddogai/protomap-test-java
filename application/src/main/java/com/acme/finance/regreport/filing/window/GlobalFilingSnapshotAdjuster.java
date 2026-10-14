package com.acme.finance.regreport.filing.window;

/** One step of the global filing snapshot calculation. */
public interface GlobalFilingSnapshotAdjuster {
    String describe();

    double adjust(GlobalFilingSnapshot item, double value);
}
