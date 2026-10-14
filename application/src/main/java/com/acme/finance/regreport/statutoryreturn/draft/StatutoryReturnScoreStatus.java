package com.acme.finance.regreport.statutoryreturn.draft;

/** Where a statutory return score is in its life cycle. */
public enum StatutoryReturnScoreStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    StatutoryReturnScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
