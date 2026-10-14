package com.acme.finance.taxops.withholding.baseline;

/** Where a withholding target is in its life cycle. */
public enum WithholdingTargetStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    WithholdingTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
