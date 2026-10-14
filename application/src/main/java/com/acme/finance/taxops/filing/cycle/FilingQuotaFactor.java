package com.acme.finance.taxops.filing.cycle;

/** One step of the filing quota calculation. */
public interface FilingQuotaFactor {
    String describe();

    double adjust(FilingQuota item, double value);
}
