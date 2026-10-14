package com.acme.finance.revrec.deferral.mapping;

/** One step of the adaptive deferral mapping calculation. */
public interface AdaptiveDeferralMappingFactor {
    String describe();

    double adjust(AdaptiveDeferralMapping item, double value);
}
