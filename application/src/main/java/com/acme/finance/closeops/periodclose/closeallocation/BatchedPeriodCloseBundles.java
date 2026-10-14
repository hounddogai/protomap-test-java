package com.acme.finance.closeops.periodclose.closeallocation;

import java.util.ArrayList;

public final class BatchedPeriodCloseBundles {
    private BatchedPeriodCloseBundles() {}

    /** Starts a batched period close bundle in status idle. */
    public static BatchedPeriodCloseBundle newBatchedPeriodCloseBundle(String code, String label) {
        return new BatchedPeriodCloseBundle(
                code,
                label,
                0.0,
                new ArrayList<>(),
                "",
                0.0,
                0,
                BatchedPeriodCloseBundleStatus.IDLE);
    }
}
