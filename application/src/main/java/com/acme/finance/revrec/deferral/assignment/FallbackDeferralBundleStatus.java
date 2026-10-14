package com.acme.finance.revrec.deferral.assignment;

/** Where a fallback deferral bundle is in its life cycle. */
public enum FallbackDeferralBundleStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    FallbackDeferralBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
