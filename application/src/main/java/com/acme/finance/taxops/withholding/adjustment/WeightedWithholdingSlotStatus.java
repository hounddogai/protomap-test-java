package com.acme.finance.taxops.withholding.adjustment;

/** Where a weighted withholding slot is in its life cycle. */
public enum WeightedWithholdingSlotStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    WeightedWithholdingSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
