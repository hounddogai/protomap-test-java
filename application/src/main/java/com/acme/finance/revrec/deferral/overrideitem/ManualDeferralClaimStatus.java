package com.acme.finance.revrec.deferral.overrideitem;

/** Where a manual deferral claim is in its life cycle. */
public enum ManualDeferralClaimStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ManualDeferralClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
