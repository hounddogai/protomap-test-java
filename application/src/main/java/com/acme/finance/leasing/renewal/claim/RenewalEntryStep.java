package com.acme.finance.leasing.renewal.claim;

/** One step of the renewal entry calculation. */
public interface RenewalEntryStep {
    String describe();

    double adjust(RenewalEntry item, double value);
}
