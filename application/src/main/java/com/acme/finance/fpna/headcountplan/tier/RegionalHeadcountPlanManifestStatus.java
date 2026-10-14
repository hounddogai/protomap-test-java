package com.acme.finance.fpna.headcountplan.tier;

/** Where a regional headcount plan manifest is in its life cycle. */
public enum RegionalHeadcountPlanManifestStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    RegionalHeadcountPlanManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
