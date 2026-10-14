package com.acme.finance.taxops.taxlot.variance;

/** Where a tax lot budget is in its life cycle. */
public enum TaxLotBudgetStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TaxLotBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
