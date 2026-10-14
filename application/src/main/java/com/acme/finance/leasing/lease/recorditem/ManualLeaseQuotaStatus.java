package com.acme.finance.leasing.lease.recorditem;

/** Where a manual lease quota is in its life cycle. */
public enum ManualLeaseQuotaStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ManualLeaseQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
