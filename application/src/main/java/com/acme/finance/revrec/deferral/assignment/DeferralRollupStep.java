package com.acme.finance.revrec.deferral.assignment;

/** One step of the deferral rollup calculation. */
public interface DeferralRollupStep {
    String describe();

    double adjust(DeferralRollup item, double value);
}
