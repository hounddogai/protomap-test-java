package com.acme.finance.credit.covenant.covenantrecord;

/** Where a manual covenant record is in its life cycle. */
public enum ManualCovenantRecordStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ManualCovenantRecordStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
