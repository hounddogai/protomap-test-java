package com.acme.finance.cashmgmt.cashposition.preference;

import java.util.ArrayList;

public final class BatchedCashPositionAllocations {
    private BatchedCashPositionAllocations() {}

    /** Starts a batched cash position allocation in status idle. */
    public static BatchedCashPositionAllocation newBatchedCashPositionAllocation(String code, String title) {
        return new BatchedCashPositionAllocation(
                code,
                title,
                0.0,
                "",
                new ArrayList<>(),
                BatchedCashPositionAllocationStatus.IDLE);
    }
}
