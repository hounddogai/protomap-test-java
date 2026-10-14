package com.acme.finance.regreport.filing.window;

/** Where a manual filing window is in its life cycle. */
public enum ManualFilingWindowStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ManualFilingWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
