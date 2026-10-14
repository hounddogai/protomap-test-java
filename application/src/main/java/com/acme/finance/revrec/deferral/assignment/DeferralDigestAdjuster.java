package com.acme.finance.revrec.deferral.assignment;

/** One step of the deferral digest calculation. */
public interface DeferralDigestAdjuster {
    String describe();

    double adjust(DeferralDigest item, double value);
}
