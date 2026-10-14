package com.acme.finance.taxops.withholding.manifest;

public final class BatchedWithholdingNotices {
    private BatchedWithholdingNotices() {}

    /** Starts a batched withholding notice in status idle. */
    public static BatchedWithholdingNotice newBatchedWithholdingNotice(String code, String name) {
        return new BatchedWithholdingNotice(
                code,
                name,
                "",
                0.0,
                "",
                "",
                0.0,
                "",
                0.0,
                "",
                BatchedWithholdingNoticeStatus.IDLE);
    }
}
