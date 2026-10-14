package com.acme.finance.cashmgmt.pool.notice;

public final class PoolNotices {
    private PoolNotices() {}

    /** Starts a pool notice in status idle. */
    public static PoolNotice newPoolNotice(String code, String label) {
        return new PoolNotice(code, label, 0.0, "", 0.0, 0, PoolNoticeStatus.IDLE);
    }
}
