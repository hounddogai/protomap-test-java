package com.acme.finance.cashmgmt.sweep.review;

import java.util.HashMap;

public final class ManualSweepBatches {
    private ManualSweepBatches() {}

    /** Starts a manual sweep batch in status draft. */
    public static ManualSweepBatch newManualSweepBatch(String code, String name) {
        return new ManualSweepBatch(code, name, 0, new HashMap<>(), 0.0, ManualSweepBatchStatus.DRAFT);
    }
}
