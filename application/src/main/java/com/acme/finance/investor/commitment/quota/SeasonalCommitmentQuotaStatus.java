package com.acme.finance.investor.commitment.quota;

/** Where a seasonal commitment quota is in its life cycle. */
public enum SeasonalCommitmentQuotaStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    SeasonalCommitmentQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
