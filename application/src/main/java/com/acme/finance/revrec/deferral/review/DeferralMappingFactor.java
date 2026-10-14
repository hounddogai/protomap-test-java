package com.acme.finance.revrec.deferral.review;

/** One step of the deferral mapping calculation. */
public interface DeferralMappingFactor {
    String describe();

    double adjust(DeferralMapping item, double value);
}
