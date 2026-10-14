package com.acme.finance.revrec.standaloneprice.adjustment;

public final class BatchedStandalonePriceClaims {
    private BatchedStandalonePriceClaims() {}

    /** Starts a batched standalone price claim in status planned. */
    public static BatchedStandalonePriceClaim newBatchedStandalonePriceClaim(String code, String title) {
        return new BatchedStandalonePriceClaim(code, title, "", "", "", 0, BatchedStandalonePriceClaimStatus.PLANNED);
    }
}
