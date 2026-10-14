package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.ArrayList;

public final class FallbackWithholdingClaims {
    private FallbackWithholdingClaims() {}

    /** Starts a fallback withholding claim in status requested. */
    public static FallbackWithholdingClaim newFallbackWithholdingClaim(String code, String name) {
        return new FallbackWithholdingClaim(
                code,
                name,
                "",
                0,
                new ArrayList<>(),
                0.0,
                "",
                false,
                "",
                FallbackWithholdingClaimStatus.REQUESTED);
    }
}
