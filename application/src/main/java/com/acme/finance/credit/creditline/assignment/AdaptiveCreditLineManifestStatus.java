package com.acme.finance.credit.creditline.assignment;

/** Where a adaptive credit line manifest is in its life cycle. */
public enum AdaptiveCreditLineManifestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AdaptiveCreditLineManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
