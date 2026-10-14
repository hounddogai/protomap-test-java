package com.acme.finance.revrec.deferral.review;

/** One step of the tiered deferral rollup calculation. */
public interface TieredDeferralRollupStep {
    String describe();

    double adjust(TieredDeferralRollup item, double value);
}
