package com.acme.finance.regreport.validation.reservation;

/** Where a adaptive validation rollup is in its life cycle. */
public enum AdaptiveValidationRollupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AdaptiveValidationRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
