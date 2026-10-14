package com.acme.finance.investor.capitalcall.tier;

/** Where a capital call mapping is in its life cycle. */
public enum CapitalCallMappingStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CapitalCallMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
