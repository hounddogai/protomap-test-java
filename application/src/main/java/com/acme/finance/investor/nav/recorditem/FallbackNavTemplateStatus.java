package com.acme.finance.investor.nav.recorditem;

/** Where a fallback nav template is in its life cycle. */
public enum FallbackNavTemplateStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    FallbackNavTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
