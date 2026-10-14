package com.acme.finance.revrec.standaloneprice.window;

/** Where a adaptive standalone price window is in its life cycle. */
public enum AdaptiveStandalonePriceWindowStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    AdaptiveStandalonePriceWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
