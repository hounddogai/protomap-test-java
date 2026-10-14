package com.acme.finance.leasing.amortization.notice;

/** Where a amortization notice is in its life cycle. */
public enum AmortizationNoticeStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AmortizationNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
