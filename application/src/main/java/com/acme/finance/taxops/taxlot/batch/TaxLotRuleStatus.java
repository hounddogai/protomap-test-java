package com.acme.finance.taxops.taxlot.batch;

/** Where a tax lot rule is in its life cycle. */
public enum TaxLotRuleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TaxLotRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
