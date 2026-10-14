package com.acme.finance.cashmgmt.pool.entry;

public final class TieredPoolNotices {
    private TieredPoolNotices() {}

    /** Starts a tiered pool notice in status open. */
    public static TieredPoolNotice newTieredPoolNotice(String code, String name) {
        return new TieredPoolNotice(code, name, false, 0.0, "", 0, false, 0, TieredPoolNoticeStatus.OPEN);
    }
}
