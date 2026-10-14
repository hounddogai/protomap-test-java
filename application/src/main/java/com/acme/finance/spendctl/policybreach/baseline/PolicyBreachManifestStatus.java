package com.acme.finance.spendctl.policybreach.baseline;

/** Where a policy breach manifest is in its life cycle. */
public enum PolicyBreachManifestStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    PolicyBreachManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
