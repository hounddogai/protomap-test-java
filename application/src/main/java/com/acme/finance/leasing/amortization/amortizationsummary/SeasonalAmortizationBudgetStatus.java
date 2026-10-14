package com.acme.finance.leasing.amortization.amortizationsummary;

/** Where a seasonal amortization budget is in its life cycle. */
public enum SeasonalAmortizationBudgetStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SeasonalAmortizationBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
