package com.acme.finance.leasing.renewal.review;

/** Where a adaptive renewal profile is in its life cycle. */
public enum AdaptiveRenewalProfileStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AdaptiveRenewalProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
