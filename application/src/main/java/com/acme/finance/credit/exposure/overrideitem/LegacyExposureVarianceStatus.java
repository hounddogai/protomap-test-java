package com.acme.finance.credit.exposure.overrideitem;

/** Where a legacy exposure variance is in its life cycle. */
public enum LegacyExposureVarianceStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    LegacyExposureVarianceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
