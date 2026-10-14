package com.acme.finance.cashmgmt.pool.allocation;

public final class PoolGroups {
    private PoolGroups() {}

    /** Starts a pool group in status new. */
    public static PoolGroup newPoolGroup(String code, String title) {
        return new PoolGroup(code, title, "", 0.0, "", "", 0.0, 0, "", PoolGroupStatus.NEW);
    }
}
