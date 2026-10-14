package com.acme.finance.taxops.taxlot.schedule;

/** Where a tax lot target is in its life cycle. */
public enum TaxLotTargetStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TaxLotTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
