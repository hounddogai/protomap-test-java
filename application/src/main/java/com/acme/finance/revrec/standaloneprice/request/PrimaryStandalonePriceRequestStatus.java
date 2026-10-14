package com.acme.finance.revrec.standaloneprice.request;

/** Where a primary standalone price request is in its life cycle. */
public enum PrimaryStandalonePriceRequestStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    PrimaryStandalonePriceRequestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
