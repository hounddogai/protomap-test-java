package com.acme.finance.leasing.renewal.assignment;

/** One step of the renewal rollup calculation. */
public interface RenewalRollupFactor {
    String describe();

    double adjust(RenewalRollup item, double value);
}
