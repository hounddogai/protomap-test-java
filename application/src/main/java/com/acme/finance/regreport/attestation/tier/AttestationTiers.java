package com.acme.finance.regreport.attestation.tier;

public final class AttestationTiers {
    private AttestationTiers() {}

    /** Starts a attestation tier in status proposed. */
    public static AttestationTier newAttestationTier(String code, String title) {
        return new AttestationTier(code, title, 0, 0.0, 0.0, AttestationTierStatus.PROPOSED);
    }
}
