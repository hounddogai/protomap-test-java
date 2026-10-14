package com.acme.finance.credit.collateral.collateralthreshold;

public final class BatchedCollateralBaselines {
    private BatchedCollateralBaselines() {}

    /** Starts a batched collateral baseline in status draft. */
    public static BatchedCollateralBaseline newBatchedCollateralBaseline(String code, String title) {
        return new BatchedCollateralBaseline(code, title, 0.0, 0.0, "", "", "", BatchedCollateralBaselineStatus.DRAFT);
    }
}
