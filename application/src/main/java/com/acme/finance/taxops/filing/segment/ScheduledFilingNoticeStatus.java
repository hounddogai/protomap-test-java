package com.acme.finance.taxops.filing.segment;

/** Where a scheduled filing notice is in its life cycle. */
public enum ScheduledFilingNoticeStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScheduledFilingNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
