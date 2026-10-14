package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

/** Where a bank statement bundle is in its life cycle. */
public enum BankStatementBundleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    BankStatementBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
