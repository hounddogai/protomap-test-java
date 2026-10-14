package com.acme.finance.fpna.headcountplan.manifest;

/** Where a headcount plan manifest is in its life cycle. */
public enum HeadcountPlanManifestStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    HeadcountPlanManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
