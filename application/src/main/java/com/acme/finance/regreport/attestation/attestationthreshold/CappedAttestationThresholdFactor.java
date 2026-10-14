package com.acme.finance.regreport.attestation.attestationthreshold;

/** One step of the capped attestation threshold calculation. */
public interface CappedAttestationThresholdFactor {
    String describe();

    double adjust(CappedAttestationThreshold item, double value);
}
