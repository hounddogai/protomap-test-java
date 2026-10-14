package com.acme.finance.cashmgmt.pool.quota;

import java.util.ArrayList;

public final class PoolBatches {
    private PoolBatches() {}

    /** Starts a pool batch in status open. */
    public static PoolBatch newPoolBatch(String code, String label) {
        return new PoolBatch(code, label, "", 0, "", new ArrayList<>(), "", "", 0, PoolBatchStatus.OPEN);
    }
}
