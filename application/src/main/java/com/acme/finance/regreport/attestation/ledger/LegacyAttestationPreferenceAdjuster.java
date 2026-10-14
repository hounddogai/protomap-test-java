package com.acme.finance.regreport.attestation.ledger;

/** One step of the legacy attestation preference calculation. */
public interface LegacyAttestationPreferenceAdjuster {
    String describe();

    double adjust(LegacyAttestationPreference item, double value);
}
