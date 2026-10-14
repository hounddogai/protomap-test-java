package com.acme.finance.regreport.filing.estimate;

/** One step of the primary filing exception calculation. */
public interface PrimaryFilingExceptionAdjuster {
    String describe();

    double adjust(PrimaryFilingException item, double value);
}
