package com.acme.finance.investor.distribution.review;

/** One step of the pending distribution override calculation. */
public interface PendingDistributionOverrideStep {
    String describe();

    double adjust(PendingDistributionOverride item, double value);
}
