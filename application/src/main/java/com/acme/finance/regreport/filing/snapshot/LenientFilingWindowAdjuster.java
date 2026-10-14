package com.acme.finance.regreport.filing.snapshot;

/** One step of the lenient filing window calculation. */
public interface LenientFilingWindowAdjuster {
    String describe();

    double adjust(LenientFilingWindow item, double value);
}
