package com.acme.finance.revrec.deferral.tier;

/** One step of the deferral threshold calculation. */
public interface DeferralThresholdStep {
    String describe();

    double adjust(DeferralThreshold item, double value);
}
