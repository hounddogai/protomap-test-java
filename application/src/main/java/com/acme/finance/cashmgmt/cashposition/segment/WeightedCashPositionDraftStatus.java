package com.acme.finance.cashmgmt.cashposition.segment;

/** Where a weighted cash position draft is in its life cycle. */
public enum WeightedCashPositionDraftStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    WeightedCashPositionDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
