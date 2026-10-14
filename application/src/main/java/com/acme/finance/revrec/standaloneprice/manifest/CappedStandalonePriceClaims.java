package com.acme.finance.revrec.standaloneprice.manifest;

public final class CappedStandalonePriceClaims {
    private CappedStandalonePriceClaims() {}

    /** Starts a capped standalone price claim in status open. */
    public static CappedStandalonePriceClaim newCappedStandalonePriceClaim(String code, String name) {
        return new CappedStandalonePriceClaim(
                code,
                name,
                0,
                "",
                "",
                0.0,
                "",
                false,
                CappedStandalonePriceClaimStatus.OPEN);
    }
}
