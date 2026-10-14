package com.acme.finance.regreport.statutoryreturn.returndraft;

/** Where a adaptive statutory return draft is in its life cycle. */
public enum AdaptiveStatutoryReturnDraftStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptiveStatutoryReturnDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
