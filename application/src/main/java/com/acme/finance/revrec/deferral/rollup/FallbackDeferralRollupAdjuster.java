package com.acme.finance.revrec.deferral.rollup;

/** One step of the fallback deferral rollup calculation. */
public interface FallbackDeferralRollupAdjuster {
    String describe();

    double adjust(FallbackDeferralRollup item, double value);
}
