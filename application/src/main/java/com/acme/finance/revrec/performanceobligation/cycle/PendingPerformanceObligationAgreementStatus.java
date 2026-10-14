package com.acme.finance.revrec.performanceobligation.cycle;

/** Where a pending performance obligation agreement is in its life cycle. */
public enum PendingPerformanceObligationAgreementStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    PendingPerformanceObligationAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
