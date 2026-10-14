package com.acme.finance.fpna.headcountplan.planbundle;

/** Where a batched headcount plan manifest is in its life cycle. */
public enum BatchedHeadcountPlanManifestStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    BatchedHeadcountPlanManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
