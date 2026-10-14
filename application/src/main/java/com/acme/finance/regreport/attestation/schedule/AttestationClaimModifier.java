package com.acme.finance.regreport.attestation.schedule;

/** One step of the attestation claim calculation. */
public interface AttestationClaimModifier {
    String describe();

    double adjust(AttestationClaim item, double value);
}
