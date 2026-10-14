package com.acme.finance.cashmgmt.bankstatement.draft;

/** Where a bank statement draft is in its life cycle. */
public enum BankStatementDraftStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    BankStatementDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
