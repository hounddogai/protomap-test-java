package com.acme.finance.taxops.withholding.schedule;

/** Where a batched withholding threshold is in its life cycle. */
public enum BatchedWithholdingThresholdStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    BatchedWithholdingThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
