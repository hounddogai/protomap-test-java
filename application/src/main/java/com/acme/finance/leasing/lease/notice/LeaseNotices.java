package com.acme.finance.leasing.lease.notice;

public final class LeaseNotices {
    private LeaseNotices() {}

    /** Starts a lease notice in status draft. */
    public static LeaseNotice newLeaseNotice(String code, String name) {
        return new LeaseNotice(code, name, 0, 0.0, 0, LeaseNoticeStatus.DRAFT);
    }
}
