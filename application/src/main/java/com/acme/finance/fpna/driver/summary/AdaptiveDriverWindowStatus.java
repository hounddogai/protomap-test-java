package com.acme.finance.fpna.driver.summary;

/** Where a adaptive driver window is in its life cycle. */
public enum AdaptiveDriverWindowStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    AdaptiveDriverWindowStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
