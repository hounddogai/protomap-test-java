package com.acme.finance.regreport.filing.baseline;

/** One step of the lenient filing group calculation. */
public interface LenientFilingGroupAdjuster {
    String describe();

    double adjust(LenientFilingGroup item, double value);
}
