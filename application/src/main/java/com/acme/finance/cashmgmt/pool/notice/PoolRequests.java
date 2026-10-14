package com.acme.finance.cashmgmt.pool.notice;

public final class PoolRequests {
    private PoolRequests() {}

    /** Starts a pool request in status open. */
    public static PoolRequest newPoolRequest(String code, String label) {
        return new PoolRequest(code, label, "", "", 0, false, "", 0, 0, PoolRequestStatus.OPEN);
    }
}
