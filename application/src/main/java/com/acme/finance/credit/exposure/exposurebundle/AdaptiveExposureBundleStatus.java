package com.acme.finance.credit.exposure.exposurebundle;

/** Where a adaptive exposure bundle is in its life cycle. */
public enum AdaptiveExposureBundleStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    AdaptiveExposureBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
