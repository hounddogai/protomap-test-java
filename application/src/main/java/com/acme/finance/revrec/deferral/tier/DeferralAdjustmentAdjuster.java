package com.acme.finance.revrec.deferral.tier;

/** One step of the deferral adjustment calculation. */
public interface DeferralAdjustmentAdjuster {
    String describe();

    double adjust(DeferralAdjustment item, double value);
}
