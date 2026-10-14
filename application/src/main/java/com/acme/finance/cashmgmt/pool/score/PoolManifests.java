package com.acme.finance.cashmgmt.pool.score;

public final class PoolManifests {
    private PoolManifests() {}

    /** Starts a pool manifest in status new. */
    public static PoolManifest newPoolManifest(String code, String name) {
        return new PoolManifest(code, name, "", "", "", "", 0.0, PoolManifestStatus.NEW);
    }
}
