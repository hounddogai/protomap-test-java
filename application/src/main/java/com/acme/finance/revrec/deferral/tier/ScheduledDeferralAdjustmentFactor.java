package com.acme.finance.revrec.deferral.tier;

/** One step of the scheduled deferral adjustment calculation. */
public interface ScheduledDeferralAdjustmentFactor {
    String describe();

    double adjust(ScheduledDeferralAdjustment item, double value);
}
