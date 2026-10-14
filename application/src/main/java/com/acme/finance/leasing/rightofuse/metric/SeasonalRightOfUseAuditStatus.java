package com.acme.finance.leasing.rightofuse.metric;

/** Where a seasonal right of use audit is in its life cycle. */
public enum SeasonalRightOfUseAuditStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SeasonalRightOfUseAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
