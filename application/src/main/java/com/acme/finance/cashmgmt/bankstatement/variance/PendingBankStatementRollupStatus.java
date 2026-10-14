package com.acme.finance.cashmgmt.bankstatement.variance;

/** Where a pending bank statement rollup is in its life cycle. */
public enum PendingBankStatementRollupStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PendingBankStatementRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
