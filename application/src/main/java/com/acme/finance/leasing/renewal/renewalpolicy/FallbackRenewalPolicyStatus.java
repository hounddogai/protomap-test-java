package com.acme.finance.leasing.renewal.renewalpolicy;

/** Where a fallback renewal policy is in its life cycle. */
public enum FallbackRenewalPolicyStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FallbackRenewalPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
