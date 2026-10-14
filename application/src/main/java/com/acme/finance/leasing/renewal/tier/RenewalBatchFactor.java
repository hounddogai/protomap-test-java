package com.acme.finance.leasing.renewal.tier;

/** One step of the renewal batch calculation. */
public interface RenewalBatchFactor {
    String describe();

    double adjust(RenewalBatch item, double value);
}
