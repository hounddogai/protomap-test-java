package com.acme.finance.taxops.taxlot.schedule;

/** Where a regional tax lot allocation is in its life cycle. */
public enum RegionalTaxLotAllocationStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RegionalTaxLotAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
