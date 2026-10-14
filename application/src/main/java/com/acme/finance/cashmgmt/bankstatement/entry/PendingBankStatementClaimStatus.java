package com.acme.finance.cashmgmt.bankstatement.entry;

/** Where a pending bank statement claim is in its life cycle. */
public enum PendingBankStatementClaimStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PendingBankStatementClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
