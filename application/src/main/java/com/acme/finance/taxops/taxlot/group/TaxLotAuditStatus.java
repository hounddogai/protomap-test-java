package com.acme.finance.taxops.taxlot.group;

/** Where a tax lot audit is in its life cycle. */
public enum TaxLotAuditStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TaxLotAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
