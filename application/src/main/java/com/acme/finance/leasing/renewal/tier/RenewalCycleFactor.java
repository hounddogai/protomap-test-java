package com.acme.finance.leasing.renewal.tier;

/** One step of the renewal cycle calculation. */
public interface RenewalCycleFactor {
    String describe();

    double adjust(RenewalCycle item, double value);
}
