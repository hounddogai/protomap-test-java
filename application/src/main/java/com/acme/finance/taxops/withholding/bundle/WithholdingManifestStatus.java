package com.acme.finance.taxops.withholding.bundle;

/** Where a withholding manifest is in its life cycle. */
public enum WithholdingManifestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WithholdingManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
