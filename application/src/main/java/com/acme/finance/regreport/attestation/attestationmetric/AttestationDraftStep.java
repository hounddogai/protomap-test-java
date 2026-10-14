package com.acme.finance.regreport.attestation.attestationmetric;

/** One step of the attestation draft calculation. */
public interface AttestationDraftStep {
    String describe();

    double adjust(AttestationDraft item, double value);
}
