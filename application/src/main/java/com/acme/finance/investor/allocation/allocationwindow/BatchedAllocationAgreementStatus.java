package com.acme.finance.investor.allocation.allocationwindow;

/** Where a batched allocation agreement is in its life cycle. */
public enum BatchedAllocationAgreementStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BatchedAllocationAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
