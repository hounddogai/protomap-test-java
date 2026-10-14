package com.acme.finance.regreport.attestation.metric;

public final class StrictAttestationClaims {
    private StrictAttestationClaims() {}

    /** Starts a strict attestation claim in status requested. */
    public static StrictAttestationClaim newStrictAttestationClaim(String code, String name) {
        return new StrictAttestationClaim(
                code,
                name,
                0.0,
                "",
                "",
                0,
                0,
                "",
                0,
                "",
                "",
                StrictAttestationClaimStatus.REQUESTED);
    }
}
