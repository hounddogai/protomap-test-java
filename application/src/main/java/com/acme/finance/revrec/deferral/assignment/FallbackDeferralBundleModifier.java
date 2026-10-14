package com.acme.finance.revrec.deferral.assignment;

/** One step of the fallback deferral bundle calculation. */
public interface FallbackDeferralBundleModifier {
    String describe();

    double adjust(FallbackDeferralBundle item, double value);
}
