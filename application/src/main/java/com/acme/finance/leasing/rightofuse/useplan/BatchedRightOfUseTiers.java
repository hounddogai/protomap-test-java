package com.acme.finance.leasing.rightofuse.useplan;

public final class BatchedRightOfUseTiers {
    private BatchedRightOfUseTiers() {}

    /** Starts a batched right of use tier in status open. */
    public static BatchedRightOfUseTier newBatchedRightOfUseTier(String code, String name) {
        return new BatchedRightOfUseTier(
                code,
                name,
                0.0,
                false,
                0,
                "",
                0,
                0,
                "",
                "",
                0.0,
                BatchedRightOfUseTierStatus.OPEN);
    }
}
