package com.acme.finance.leasing.rightofuse.allocation;

/** Where a weighted right of use draft is in its life cycle. */
public enum WeightedRightOfUseDraftStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    WeightedRightOfUseDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
