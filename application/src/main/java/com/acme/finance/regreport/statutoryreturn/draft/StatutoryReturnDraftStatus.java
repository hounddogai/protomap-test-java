package com.acme.finance.regreport.statutoryreturn.draft;

/** Where a statutory return draft is in its life cycle. */
public enum StatutoryReturnDraftStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    StatutoryReturnDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
