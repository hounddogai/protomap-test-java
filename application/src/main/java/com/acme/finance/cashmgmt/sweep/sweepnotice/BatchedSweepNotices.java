package com.acme.finance.cashmgmt.sweep.sweepnotice;

public final class BatchedSweepNotices {
    private BatchedSweepNotices() {}

    /** Starts a batched sweep notice in status new. */
    public static BatchedSweepNotice newBatchedSweepNotice(String code, String name) {
        return new BatchedSweepNotice(code, name, 0, 0.0, 0.0, 0.0, 0, 0.0, BatchedSweepNoticeStatus.NEW);
    }
}
