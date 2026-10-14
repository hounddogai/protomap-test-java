package com.acme.finance.regreport.filing.audit;

/** Where a pending filing draft is in its life cycle. */
public enum PendingFilingDraftStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    PendingFilingDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
