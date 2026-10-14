package com.acme.finance.leasing.rightofuse.manifest;

/** Where a adaptive right of use target is in its life cycle. */
public enum AdaptiveRightOfUseTargetStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    AdaptiveRightOfUseTargetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
