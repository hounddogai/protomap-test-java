package com.acme.finance.taxops.provision.provisionsummary;

/** Where a seasonal provision profile is in its life cycle. */
public enum SeasonalProvisionProfileStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SeasonalProvisionProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
