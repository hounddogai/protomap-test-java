package com.acme.finance.credit.rating.draft;

/** Where a lenient rating forecast is in its life cycle. */
public enum LenientRatingForecastStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    LenientRatingForecastStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
