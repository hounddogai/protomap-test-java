package com.acme.finance.fpna.planversion.baseline;

public final class BatchedPlanVersionNotices {
    private BatchedPlanVersionNotices() {}

    /** Starts a batched plan version notice in status proposed. */
    public static BatchedPlanVersionNotice newBatchedPlanVersionNotice(String code, String name) {
        return new BatchedPlanVersionNotice(
                code,
                name,
                0,
                "",
                0.0,
                0.0,
                "",
                0,
                "",
                0,
                BatchedPlanVersionNoticeStatus.PROPOSED);
    }
}
