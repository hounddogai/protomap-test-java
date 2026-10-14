package com.acme.finance.regreport.attestation.tier;

/** One step of the attestation tier calculation. */
public interface AttestationTierAdjuster {
    String describe();

    double adjust(AttestationTier item, double value);
}
