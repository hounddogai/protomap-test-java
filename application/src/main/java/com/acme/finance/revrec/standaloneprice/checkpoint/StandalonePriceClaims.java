package com.acme.finance.revrec.standaloneprice.checkpoint;

public final class StandalonePriceClaims {
    private StandalonePriceClaims() {}

    /** Starts a standalone price claim in status requested. */
    public static StandalonePriceClaim newStandalonePriceClaim(String code, String label) {
        return new StandalonePriceClaim(
                code,
                label,
                "",
                "",
                0.0,
                0.0,
                false,
                0,
                false,
                "",
                0.0,
                StandalonePriceClaimStatus.REQUESTED);
    }
}
