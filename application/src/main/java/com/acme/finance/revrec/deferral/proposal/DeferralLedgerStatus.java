package com.acme.finance.revrec.deferral.proposal;

/** Where a deferral ledger is in its life cycle. */
public enum DeferralLedgerStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DeferralLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
