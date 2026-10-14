package com.acme.finance.taxops.taxlot.bundle;

/** Where a fallback tax lot budget is in its life cycle. */
public enum FallbackTaxLotBudgetStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    FallbackTaxLotBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
