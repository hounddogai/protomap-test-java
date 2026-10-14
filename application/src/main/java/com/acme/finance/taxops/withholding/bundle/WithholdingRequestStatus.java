package com.acme.finance.taxops.withholding.bundle;

/** Where a withholding request is in its life cycle. */
public enum WithholdingRequestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WithholdingRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
