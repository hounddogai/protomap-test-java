package com.acme.finance.revrec.standaloneprice.score;

/** Where a standalone price score is in its life cycle. */
public enum StandalonePriceScoreStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    StandalonePriceScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
