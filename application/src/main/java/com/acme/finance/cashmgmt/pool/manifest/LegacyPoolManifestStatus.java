package com.acme.finance.cashmgmt.pool.manifest;

/** Where a legacy pool manifest is in its life cycle. */
public enum LegacyPoolManifestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LegacyPoolManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
