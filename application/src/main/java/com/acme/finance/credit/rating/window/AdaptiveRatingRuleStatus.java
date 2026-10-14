package com.acme.finance.credit.rating.window;

/** Where a adaptive rating rule is in its life cycle. */
public enum AdaptiveRatingRuleStatus {
    REQUESTED("requested"),
    GRANTED("granted"),
    REVOKED("revoked"),
    EXPIRED("expired");

    private final String wire;

    AdaptiveRatingRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
