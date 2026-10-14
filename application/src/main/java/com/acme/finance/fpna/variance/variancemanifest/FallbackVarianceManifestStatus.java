package com.acme.finance.fpna.variance.variancemanifest;

/** Where a fallback variance manifest is in its life cycle. */
public enum FallbackVarianceManifestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FallbackVarianceManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
