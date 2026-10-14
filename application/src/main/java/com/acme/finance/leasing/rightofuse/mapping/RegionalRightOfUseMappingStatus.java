package com.acme.finance.leasing.rightofuse.mapping;

/** Where a regional right of use mapping is in its life cycle. */
public enum RegionalRightOfUseMappingStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RegionalRightOfUseMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
