package com.acme.finance.regreport.filing.window;

/** One step of the manual filing window calculation. */
public interface ManualFilingWindowAdjuster {
    String describe();

    double adjust(ManualFilingWindow item, double value);
}
