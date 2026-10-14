package com.acme.finance.regreport.statutoryreturn.proposal;

/** Where a strict statutory return draft is in its life cycle. */
public enum StrictStatutoryReturnDraftStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    StrictStatutoryReturnDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
