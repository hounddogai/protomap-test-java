package com.acme.finance.regreport.attestation.schedule;

public final class AttestationClaims {
    private AttestationClaims() {}

    /** Starts a attestation claim in status idle. */
    public static AttestationClaim newAttestationClaim(String code, String title) {
        return new AttestationClaim(code, title, 0, "", 0, 0, AttestationClaimStatus.IDLE);
    }
}
