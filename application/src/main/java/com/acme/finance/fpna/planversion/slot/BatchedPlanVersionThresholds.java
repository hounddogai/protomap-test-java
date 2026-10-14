package com.acme.finance.fpna.planversion.slot;

import java.util.ArrayList;

public final class BatchedPlanVersionThresholds {
    private BatchedPlanVersionThresholds() {}

    /** Starts a batched plan version threshold in status planned. */
    public static BatchedPlanVersionThreshold newBatchedPlanVersionThreshold(String code, String label) {
        return new BatchedPlanVersionThreshold(
                code,
                label,
                new ArrayList<>(),
                0,
                "",
                false,
                0.0,
                0.0,
                BatchedPlanVersionThresholdStatus.PLANNED);
    }
}
