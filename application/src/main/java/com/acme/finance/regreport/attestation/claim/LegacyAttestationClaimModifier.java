package com.acme.finance.regreport.attestation.claim;

/** One step of the legacy attestation claim calculation. */
public interface LegacyAttestationClaimModifier {
    String describe();

    double adjust(LegacyAttestationClaim item, double value);
}
