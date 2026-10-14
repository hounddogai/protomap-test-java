package com.acme.finance.cashmgmt.bankstatement.recorditem;

/** Where a rolling bank statement reservation is in its life cycle. */
public enum RollingBankStatementReservationStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RollingBankStatementReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
