package com.acme.finance.cashmgmt.sweep.notice;

public final class SweepNotices {
    private SweepNotices() {}

    /** Starts a sweep notice in status proposed. */
    public static SweepNotice newSweepNotice(String code, String label) {
        return new SweepNotice(code, label, 0.0, 0.0, false, "", SweepNoticeStatus.PROPOSED);
    }
}
