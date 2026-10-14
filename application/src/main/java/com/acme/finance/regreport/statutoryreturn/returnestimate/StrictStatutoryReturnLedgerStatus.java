package com.acme.finance.regreport.statutoryreturn.returnestimate;

/** Where a strict statutory return ledger is in its life cycle. */
public enum StrictStatutoryReturnLedgerStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StrictStatutoryReturnLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
