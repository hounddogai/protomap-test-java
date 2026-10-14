package com.acme.finance.investor.fund.preference;

/** Where a fallback fund preference is in its life cycle. */
public enum FallbackFundPreferenceStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    FallbackFundPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
