package com.acme.finance.revrec.deferral.allocation;

/** One step of the deferral claim calculation. */
public interface DeferralClaimStep {
    String describe();

    double adjust(DeferralClaim item, double value);
}
