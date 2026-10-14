package com.acme.finance.taxops.taxlot.preference;

/** Where a primary tax lot threshold is in its life cycle. */
public enum PrimaryTaxLotThresholdStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PrimaryTaxLotThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
