package com.acme.finance.regreport.filing.template;

/** Where a filing segment is in its life cycle. */
public enum FilingSegmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    FilingSegmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
