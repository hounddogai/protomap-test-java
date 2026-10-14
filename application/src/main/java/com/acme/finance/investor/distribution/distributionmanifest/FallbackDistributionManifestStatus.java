package com.acme.finance.investor.distribution.distributionmanifest;

/** Where a fallback distribution manifest is in its life cycle. */
public enum FallbackDistributionManifestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FallbackDistributionManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
