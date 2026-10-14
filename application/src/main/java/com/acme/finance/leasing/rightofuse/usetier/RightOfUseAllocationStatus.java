package com.acme.finance.leasing.rightofuse.usetier;

/** Where a right of use allocation is in its life cycle. */
public enum RightOfUseAllocationStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RightOfUseAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
