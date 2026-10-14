package com.acme.finance.cashmgmt.bankstatement.variance;

/** Where a bank statement variance is in its life cycle. */
public enum BankStatementVarianceStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    BankStatementVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
