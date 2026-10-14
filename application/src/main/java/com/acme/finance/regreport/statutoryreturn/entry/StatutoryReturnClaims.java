package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.HashMap;

public final class StatutoryReturnClaims {
    private StatutoryReturnClaims() {}

    /** Starts a statutory return claim in status new. */
    public static StatutoryReturnClaim newStatutoryReturnClaim(String code, String label) {
        return new StatutoryReturnClaim(
                code,
                label,
                0.0,
                "",
                0,
                0.0,
                false,
                "",
                0,
                new HashMap<>(),
                0.0,
                StatutoryReturnClaimStatus.NEW);
    }
}
