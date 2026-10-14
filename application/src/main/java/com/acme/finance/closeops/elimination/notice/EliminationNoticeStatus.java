package com.acme.finance.closeops.elimination.notice;

/** Where a elimination notice is in its life cycle. */
public enum EliminationNoticeStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    EliminationNoticeStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
