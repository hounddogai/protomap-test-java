package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;

public final class RollingCollateralBatches {
    private RollingCollateralBatches() {}

    /** Starts a rolling collateral batch in status open. */
    public static RollingCollateralBatch newRollingCollateralBatch(String code, String label) {
        return new RollingCollateralBatch(
                code,
                label,
                "",
                0,
                0.0,
                0,
                0.0,
                "",
                new ArrayList<>(),
                0,
                RollingCollateralBatchStatus.OPEN);
    }
}
