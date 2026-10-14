package com.acme.finance.cashmgmt.bankstatement.manifest;

/** Where a manual bank statement rollup is in its life cycle. */
public enum ManualBankStatementRollupStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ManualBankStatementRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
