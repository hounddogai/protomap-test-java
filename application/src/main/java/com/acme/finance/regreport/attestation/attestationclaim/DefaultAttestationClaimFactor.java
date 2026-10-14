package com.acme.finance.regreport.attestation.attestationclaim;

/** One step of the default attestation claim calculation. */
public interface DefaultAttestationClaimFactor {
    String describe();

    double adjust(DefaultAttestationClaim item, double value);
}
