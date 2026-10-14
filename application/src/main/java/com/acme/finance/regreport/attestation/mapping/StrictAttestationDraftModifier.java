package com.acme.finance.regreport.attestation.mapping;

/** One step of the strict attestation draft calculation. */
public interface StrictAttestationDraftModifier {
    String describe();

    double adjust(StrictAttestationDraft item, double value);
}
