package com.acme.finance.investor.nav.preference;

/** Where a default nav preference is in its life cycle. */
public enum DefaultNavPreferenceStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    DefaultNavPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
