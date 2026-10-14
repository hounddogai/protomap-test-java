package com.acme.finance.revrec.deferral.adjustment;

/** One step of the rolling deferral adjustment calculation. */
public interface RollingDeferralAdjustmentFactor {
    String describe();

    double adjust(RollingDeferralAdjustment item, double value);
}
