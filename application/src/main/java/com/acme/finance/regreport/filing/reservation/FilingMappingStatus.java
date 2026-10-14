package com.acme.finance.regreport.filing.reservation;

/** Where a filing mapping is in its life cycle. */
public enum FilingMappingStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    FilingMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
