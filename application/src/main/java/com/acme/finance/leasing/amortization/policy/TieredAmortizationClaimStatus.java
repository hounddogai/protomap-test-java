package com.acme.finance.leasing.amortization.policy;

/** Where a tiered amortization claim is in its life cycle. */
public enum TieredAmortizationClaimStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TieredAmortizationClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
