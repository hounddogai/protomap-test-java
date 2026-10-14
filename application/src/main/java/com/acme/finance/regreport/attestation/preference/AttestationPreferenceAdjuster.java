package com.acme.finance.regreport.attestation.preference;

/** One step of the attestation preference calculation. */
public interface AttestationPreferenceAdjuster {
    String describe();

    double adjust(AttestationPreference item, double value);
}
