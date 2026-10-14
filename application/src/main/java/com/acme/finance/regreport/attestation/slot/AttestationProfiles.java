package com.acme.finance.regreport.attestation.slot;

public final class AttestationProfiles {
    private AttestationProfiles() {}

    /** Starts a attestation profile in status new. */
    public static AttestationProfile newAttestationProfile(String code, String title) {
        return new AttestationProfile(code, title, 0, "", 0.0, 0.0, false, 0, AttestationProfileStatus.NEW);
    }
}
