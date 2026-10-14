package com.acme.finance.cashmgmt.pool.slot;

public final class PoolDigests {
    private PoolDigests() {}

    /** Starts a pool digest in status draft. */
    public static PoolDigest newPoolDigest(String code, String name) {
        return new PoolDigest(code, name, 0.0, "", 0.0, 0, "", PoolDigestStatus.DRAFT);
    }
}
