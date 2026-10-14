package com.acme.finance.cashmgmt.sweep.target;

public final class PendingSweepNotices {
    private PendingSweepNotices() {}

    /** Starts a pending sweep notice in status proposed. */
    public static PendingSweepNotice newPendingSweepNotice(String code, String name) {
        return new PendingSweepNotice(code, name, "", 0.0, "", PendingSweepNoticeStatus.PROPOSED);
    }
}
