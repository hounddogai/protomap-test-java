package com.acme.finance.leasing.amortization.amortizationoverride;

/** Where a manual amortization bundle is in its life cycle. */
public enum ManualAmortizationBundleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ManualAmortizationBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
