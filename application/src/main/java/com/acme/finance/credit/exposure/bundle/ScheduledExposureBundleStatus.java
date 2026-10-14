package com.acme.finance.credit.exposure.bundle;

/** Where a scheduled exposure bundle is in its life cycle. */
public enum ScheduledExposureBundleStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ScheduledExposureBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
