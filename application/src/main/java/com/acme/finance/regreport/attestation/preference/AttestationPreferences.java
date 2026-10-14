package com.acme.finance.regreport.attestation.preference;

public final class AttestationPreferences {
    private AttestationPreferences() {}

    /** Starts a attestation preference in status proposed. */
    public static AttestationPreference newAttestationPreference(String code, String label) {
        return new AttestationPreference(code, label, "", 0.0, 0, "", 0.0, AttestationPreferenceStatus.PROPOSED);
    }
}
