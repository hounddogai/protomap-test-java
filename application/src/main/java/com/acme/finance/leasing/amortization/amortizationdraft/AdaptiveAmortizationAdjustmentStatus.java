package com.acme.finance.leasing.amortization.amortizationdraft;

/** Where a adaptive amortization adjustment is in its life cycle. */
public enum AdaptiveAmortizationAdjustmentStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AdaptiveAmortizationAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
