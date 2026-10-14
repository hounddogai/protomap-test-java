package com.acme.finance.fpna.variance.cycle;

/** Where a variance ledger is in its life cycle. */
public enum VarianceLedgerStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    VarianceLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
