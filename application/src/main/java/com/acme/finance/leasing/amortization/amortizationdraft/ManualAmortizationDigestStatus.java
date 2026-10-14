package com.acme.finance.leasing.amortization.amortizationdraft;

/** Where a manual amortization digest is in its life cycle. */
public enum ManualAmortizationDigestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    ManualAmortizationDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
