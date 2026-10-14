package com.acme.finance.regreport.attestation.attestationclaim;

public final class DefaultAttestationClaims {
    private DefaultAttestationClaims() {}

    /** Starts a default attestation claim in status open. */
    public static DefaultAttestationClaim newDefaultAttestationClaim(String code, String title) {
        return new DefaultAttestationClaim(code, title, "", false, 0.0, 0, DefaultAttestationClaimStatus.OPEN);
    }
}
