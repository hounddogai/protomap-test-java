package com.acme.finance.leasing.renewal.entry;

/** One step of the weighted renewal entry calculation. */
public interface WeightedRenewalEntryFactor {
    String describe();

    double adjust(WeightedRenewalEntry item, double value);
}
