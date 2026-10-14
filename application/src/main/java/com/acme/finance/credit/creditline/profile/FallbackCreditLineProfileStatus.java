package com.acme.finance.credit.creditline.profile;

/** Where a fallback credit line profile is in its life cycle. */
public enum FallbackCreditLineProfileStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    FallbackCreditLineProfileStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
