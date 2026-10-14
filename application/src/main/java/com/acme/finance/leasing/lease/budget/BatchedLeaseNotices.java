package com.acme.finance.leasing.lease.budget;

public final class BatchedLeaseNotices {
    private BatchedLeaseNotices() {}

    /** Starts a batched lease notice in status created. */
    public static BatchedLeaseNotice newBatchedLeaseNotice(String code, String label) {
        return new BatchedLeaseNotice(code, label, "", 0, "", false, "", 0.0, BatchedLeaseNoticeStatus.CREATED);
    }
}
