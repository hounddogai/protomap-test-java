package com.acme.finance.taxops.withholding.estimate;

/** Where a batched withholding estimate is in its life cycle. */
public enum BatchedWithholdingEstimateStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    BatchedWithholdingEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
