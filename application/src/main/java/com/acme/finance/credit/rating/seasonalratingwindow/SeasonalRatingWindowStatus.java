package com.acme.finance.credit.rating.seasonalratingwindow;

/** Where a seasonal rating window is in its life cycle. */
public enum SeasonalRatingWindowStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SeasonalRatingWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
