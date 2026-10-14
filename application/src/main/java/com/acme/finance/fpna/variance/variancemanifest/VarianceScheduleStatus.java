package com.acme.finance.fpna.variance.variancemanifest;

/** Where a variance schedule is in its life cycle. */
public enum VarianceScheduleStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    VarianceScheduleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
