package com.acme.finance.credit.covenant.cycle;

/** Where a covenant manifest is in its life cycle. */
public enum CovenantManifestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CovenantManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
