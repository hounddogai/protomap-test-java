package com.acme.finance.cashmgmt.bankstatement.milestone;

/** Where a adaptive bank statement record is in its life cycle. */
public enum AdaptiveBankStatementRecordStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AdaptiveBankStatementRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
