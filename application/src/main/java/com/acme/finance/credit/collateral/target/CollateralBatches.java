package com.acme.finance.credit.collateral.target;

public final class CollateralBatches {
    private CollateralBatches() {}

    /** Starts a collateral batch in status requested. */
    public static CollateralBatch newCollateralBatch(String code, String name) {
        return new CollateralBatch(code, name, false, 0, 0, "", "", "", "", "", 0, CollateralBatchStatus.REQUESTED);
    }
}
