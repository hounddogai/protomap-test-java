package com.acme.finance.regreport.attestation.attestationmetric;

/** One step of the adaptive attestation digest calculation. */
public interface AdaptiveAttestationDigestAdjuster {
    String describe();

    double adjust(AdaptiveAttestationDigest item, double value);
}
