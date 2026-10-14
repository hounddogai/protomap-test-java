package com.acme.finance.regreport.statutoryreturn.entry;

/** One step of the statutory return profile calculation. */
public interface StatutoryReturnProfileAdjuster {
    String describe();

    double adjust(StatutoryReturnProfile item, double value);
}
