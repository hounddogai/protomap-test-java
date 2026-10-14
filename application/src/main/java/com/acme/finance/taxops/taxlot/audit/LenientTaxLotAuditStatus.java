package com.acme.finance.taxops.taxlot.audit;

/** Where a lenient tax lot audit is in its life cycle. */
public enum LenientTaxLotAuditStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    LenientTaxLotAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
