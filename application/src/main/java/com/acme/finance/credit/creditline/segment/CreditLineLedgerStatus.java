package com.acme.finance.credit.creditline.segment;

/** Where a credit line ledger is in its life cycle. */
public enum CreditLineLedgerStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CreditLineLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
