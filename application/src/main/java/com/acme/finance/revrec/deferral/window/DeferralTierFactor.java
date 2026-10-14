package com.acme.finance.revrec.deferral.window;

/** One step of the deferral tier calculation. */
public interface DeferralTierFactor {
    String describe();

    double adjust(DeferralTier item, double value);
}
