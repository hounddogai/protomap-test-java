package com.acme.finance.leasing.amortization.reservation;

/** Where a manual amortization claim is in its life cycle. */
public enum ManualAmortizationClaimStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ManualAmortizationClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
