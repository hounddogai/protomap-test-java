package com.acme.finance.leasing.renewal.draft;

/** One step of the renewal target calculation. */
public interface RenewalTargetFactor {
    String describe();

    double adjust(RenewalTarget item, double value);
}
