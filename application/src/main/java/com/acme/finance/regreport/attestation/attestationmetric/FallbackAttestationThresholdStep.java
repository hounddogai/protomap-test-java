package com.acme.finance.regreport.attestation.attestationmetric;

/** One step of the fallback attestation threshold calculation. */
public interface FallbackAttestationThresholdStep {
    String describe();

    double adjust(FallbackAttestationThreshold item, double value);
}
