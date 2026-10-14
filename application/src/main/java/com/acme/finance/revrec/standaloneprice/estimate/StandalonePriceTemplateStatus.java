package com.acme.finance.revrec.standaloneprice.estimate;

/** Where a standalone price template is in its life cycle. */
public enum StandalonePriceTemplateStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    StandalonePriceTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
