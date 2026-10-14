package com.acme.finance.regreport.filing.tier;

/** One step of the strict filing request calculation. */
public interface StrictFilingRequestAdjuster {
    String describe();

    double adjust(StrictFilingRequest item, double value);
}
