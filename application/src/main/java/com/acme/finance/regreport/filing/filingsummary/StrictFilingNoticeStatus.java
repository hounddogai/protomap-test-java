package com.acme.finance.regreport.filing.filingsummary;

/** Where a strict filing notice is in its life cycle. */
public enum StrictFilingNoticeStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    StrictFilingNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
