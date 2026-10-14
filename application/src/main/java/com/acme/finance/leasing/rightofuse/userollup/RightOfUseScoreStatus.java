package com.acme.finance.leasing.rightofuse.userollup;

/** Where a right of use score is in its life cycle. */
public enum RightOfUseScoreStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RightOfUseScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
