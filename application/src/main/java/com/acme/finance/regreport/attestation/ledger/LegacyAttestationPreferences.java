package com.acme.finance.regreport.attestation.ledger;

public final class LegacyAttestationPreferences {
    private LegacyAttestationPreferences() {}

    /** Starts a legacy attestation preference in status new. */
    public static LegacyAttestationPreference newLegacyAttestationPreference(String code, String label) {
        return new LegacyAttestationPreference(code, label, "", "", 0, "", "", LegacyAttestationPreferenceStatus.NEW);
    }
}
