package com.acme.finance.fpna.driver.forecast;

/** Where a driver batch is in its life cycle. */
public enum DriverBatchStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    DriverBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
