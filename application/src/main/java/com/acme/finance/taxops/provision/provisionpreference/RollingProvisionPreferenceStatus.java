package com.acme.finance.taxops.provision.provisionpreference;

/** Where a rolling provision preference is in its life cycle. */
public enum RollingProvisionPreferenceStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    RollingProvisionPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
