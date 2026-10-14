package com.acme.finance.taxops.taxreturn.assignment;

/** Where a capped tax return batch is in its life cycle. */
public enum CappedTaxReturnBatchStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    CappedTaxReturnBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
