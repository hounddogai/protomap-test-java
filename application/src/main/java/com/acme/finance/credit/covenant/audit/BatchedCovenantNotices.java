package com.acme.finance.credit.covenant.audit;

public final class BatchedCovenantNotices {
    private BatchedCovenantNotices() {}

    /** Starts a batched covenant notice in status proposed. */
    public static BatchedCovenantNotice newBatchedCovenantNotice(String code, String name) {
        return new BatchedCovenantNotice(
                code,
                name,
                "",
                "",
                0.0,
                0.0,
                "",
                0,
                0.0,
                "",
                false,
                BatchedCovenantNoticeStatus.PROPOSED);
    }
}
