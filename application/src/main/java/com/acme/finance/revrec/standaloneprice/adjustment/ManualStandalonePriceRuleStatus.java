package com.acme.finance.revrec.standaloneprice.adjustment;

/** Where a manual standalone price rule is in its life cycle. */
public enum ManualStandalonePriceRuleStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    ManualStandalonePriceRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
