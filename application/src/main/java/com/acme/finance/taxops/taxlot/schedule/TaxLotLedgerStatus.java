package com.acme.finance.taxops.taxlot.schedule;

/** Where a tax lot ledger is in its life cycle. */
public enum TaxLotLedgerStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TaxLotLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
