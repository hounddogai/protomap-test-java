package com.acme.finance.leasing.rightofuse.proposal;

/** Where a adaptive right of use quota is in its life cycle. */
public enum AdaptiveRightOfUseQuotaStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    AdaptiveRightOfUseQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
