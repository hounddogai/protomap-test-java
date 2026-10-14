package com.acme.finance.regreport.validation.claim;

/** One step of the scheduled validation claim calculation. */
public interface ScheduledValidationClaimAdjuster {
    String describe();

    double adjust(ScheduledValidationClaim item, double value);
}
