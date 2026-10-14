package com.acme.finance.revrec.deferral.overrideitem;

/** One step of the manual deferral claim calculation. */
public interface ManualDeferralClaimModifier {
    String describe();

    double adjust(ManualDeferralClaim item, double value);
}
