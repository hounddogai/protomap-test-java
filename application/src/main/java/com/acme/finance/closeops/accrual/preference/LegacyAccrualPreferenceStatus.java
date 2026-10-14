package com.acme.finance.closeops.accrual.preference;

/** Where a legacy accrual preference is in its life cycle. */
public enum LegacyAccrualPreferenceStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LegacyAccrualPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
