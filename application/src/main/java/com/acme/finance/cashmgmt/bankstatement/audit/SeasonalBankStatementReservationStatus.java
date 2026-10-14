package com.acme.finance.cashmgmt.bankstatement.audit;

/** Where a seasonal bank statement reservation is in its life cycle. */
public enum SeasonalBankStatementReservationStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SeasonalBankStatementReservationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
