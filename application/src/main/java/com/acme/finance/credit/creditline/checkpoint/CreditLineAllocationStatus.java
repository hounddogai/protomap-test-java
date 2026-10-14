package com.acme.finance.credit.creditline.checkpoint;

/** Where a credit line allocation is in its life cycle. */
public enum CreditLineAllocationStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CreditLineAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
