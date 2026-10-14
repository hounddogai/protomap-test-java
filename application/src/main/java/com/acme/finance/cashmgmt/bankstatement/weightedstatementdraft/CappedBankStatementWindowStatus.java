package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

/** Where a capped bank statement window is in its life cycle. */
public enum CappedBankStatementWindowStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    CappedBankStatementWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
