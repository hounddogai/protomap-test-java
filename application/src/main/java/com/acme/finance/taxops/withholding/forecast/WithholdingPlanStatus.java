package com.acme.finance.taxops.withholding.forecast;

/** Where a withholding plan is in its life cycle. */
public enum WithholdingPlanStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    WithholdingPlanStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
