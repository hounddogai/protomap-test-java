package com.acme.finance.leasing.rightofuse.proposal;

/** Where a right of use mapping is in its life cycle. */
public enum RightOfUseMappingStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RightOfUseMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
