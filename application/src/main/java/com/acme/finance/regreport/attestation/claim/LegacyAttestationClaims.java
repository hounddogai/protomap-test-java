package com.acme.finance.regreport.attestation.claim;

public final class LegacyAttestationClaims {
    private LegacyAttestationClaims() {}

    /** Starts a legacy attestation claim in status new. */
    public static LegacyAttestationClaim newLegacyAttestationClaim(String code, String label) {
        return new LegacyAttestationClaim(code, label, "", "", 0, 0, "", LegacyAttestationClaimStatus.NEW);
    }
}
