package com.acme.finance.cashmgmt.sweep.overrideitem;

/** Where a fallback sweep override is in its life cycle. */
public enum FallbackSweepOverrideStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    FallbackSweepOverrideStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
