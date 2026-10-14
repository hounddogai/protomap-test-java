package com.acme.finance.fpna.allocation.allocationslot;

/** Where a global allocation audit is in its life cycle. */
public enum GlobalAllocationAuditStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    GlobalAllocationAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
