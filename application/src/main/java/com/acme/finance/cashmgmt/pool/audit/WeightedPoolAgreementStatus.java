package com.acme.finance.cashmgmt.pool.audit;

/** Where a weighted pool agreement is in its life cycle. */
public enum WeightedPoolAgreementStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    WeightedPoolAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
