package com.acme.finance.leasing.renewal.group;

/** Where a regional renewal notice is in its life cycle. */
public enum RegionalRenewalNoticeStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RegionalRenewalNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
