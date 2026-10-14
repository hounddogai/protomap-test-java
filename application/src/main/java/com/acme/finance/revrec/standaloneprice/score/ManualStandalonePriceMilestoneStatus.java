package com.acme.finance.revrec.standaloneprice.score;

/** Where a manual standalone price milestone is in its life cycle. */
public enum ManualStandalonePriceMilestoneStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ManualStandalonePriceMilestoneStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
