package com.acme.finance.fpna.allocation.manifest;

/** Where a tiered allocation manifest is in its life cycle. */
public enum TieredAllocationManifestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredAllocationManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
