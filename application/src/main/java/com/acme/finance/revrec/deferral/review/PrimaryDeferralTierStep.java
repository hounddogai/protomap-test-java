package com.acme.finance.revrec.deferral.review;

/** One step of the primary deferral tier calculation. */
public interface PrimaryDeferralTierStep {
    String describe();

    double adjust(PrimaryDeferralTier item, double value);
}
