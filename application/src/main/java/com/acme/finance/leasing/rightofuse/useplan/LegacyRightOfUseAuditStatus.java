package com.acme.finance.leasing.rightofuse.useplan;

/** Where a legacy right of use audit is in its life cycle. */
public enum LegacyRightOfUseAuditStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    LegacyRightOfUseAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
