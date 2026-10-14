package com.acme.finance.revrec.standaloneprice.adjustment;

/** Where a batched standalone price claim is in its life cycle. */
public enum BatchedStandalonePriceClaimStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    BatchedStandalonePriceClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
