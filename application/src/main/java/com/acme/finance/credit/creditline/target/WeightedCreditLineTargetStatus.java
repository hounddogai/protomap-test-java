package com.acme.finance.credit.creditline.target;

/** Where a weighted credit line target is in its life cycle. */
public enum WeightedCreditLineTargetStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WeightedCreditLineTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
