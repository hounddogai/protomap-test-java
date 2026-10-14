package com.acme.finance.leasing.amortization.audit;

/** Where a legacy amortization adjustment is in its life cycle. */
public enum LegacyAmortizationAdjustmentStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LegacyAmortizationAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
