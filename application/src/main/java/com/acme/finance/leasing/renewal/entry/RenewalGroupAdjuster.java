package com.acme.finance.leasing.renewal.entry;

/** One step of the renewal group calculation. */
public interface RenewalGroupAdjuster {
    String describe();

    double adjust(RenewalGroup item, double value);
}
