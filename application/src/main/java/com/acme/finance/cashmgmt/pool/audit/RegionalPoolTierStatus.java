package com.acme.finance.cashmgmt.pool.audit;

/** Where a regional pool tier is in its life cycle. */
public enum RegionalPoolTierStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RegionalPoolTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
