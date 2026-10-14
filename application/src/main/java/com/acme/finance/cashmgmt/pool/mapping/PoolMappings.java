package com.acme.finance.cashmgmt.pool.mapping;

public final class PoolMappings {
    private PoolMappings() {}

    /** Starts a pool mapping in status draft. */
    public static PoolMapping newPoolMapping(String code, String label) {
        return new PoolMapping(code, label, "", 0, "", PoolMappingStatus.DRAFT);
    }
}
