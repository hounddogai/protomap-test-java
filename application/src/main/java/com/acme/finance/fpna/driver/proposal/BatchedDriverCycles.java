package com.acme.finance.fpna.driver.proposal;

public final class BatchedDriverCycles {
    private BatchedDriverCycles() {}

    /** Starts a batched driver cycle in status proposed. */
    public static BatchedDriverCycle newBatchedDriverCycle(String code, String title) {
        return new BatchedDriverCycle(code, title, "", 0.0, "", "", "", 0, BatchedDriverCycleStatus.PROPOSED);
    }
}
