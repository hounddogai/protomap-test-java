package com.acme.finance.credit.collateral.bundle;

import java.util.HashMap;

public final class BatchedCollateralBundles {
    private BatchedCollateralBundles() {}

    /** Starts a batched collateral bundle in status open. */
    public static BatchedCollateralBundle newBatchedCollateralBundle(String code, String name) {
        return new BatchedCollateralBundle(
                code,
                name,
                "",
                "",
                new HashMap<>(),
                0.0,
                BatchedCollateralBundleStatus.OPEN);
    }
}
