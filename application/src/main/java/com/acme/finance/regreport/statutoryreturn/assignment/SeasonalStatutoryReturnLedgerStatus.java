package com.acme.finance.regreport.statutoryreturn.assignment;

/** Where a seasonal statutory return ledger is in its life cycle. */
public enum SeasonalStatutoryReturnLedgerStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    SeasonalStatutoryReturnLedgerStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
