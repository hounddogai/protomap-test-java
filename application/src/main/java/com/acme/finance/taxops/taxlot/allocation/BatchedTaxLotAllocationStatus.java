package com.acme.finance.taxops.taxlot.allocation;

/** Where a batched tax lot allocation is in its life cycle. */
public enum BatchedTaxLotAllocationStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    BatchedTaxLotAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
