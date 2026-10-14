package com.acme.finance.cashmgmt.pool.score;

/** Where a pool manifest is in its life cycle. */
public enum PoolManifestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PoolManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
