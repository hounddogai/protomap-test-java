package com.acme.finance.regreport.validation.milestone;

/** Where a fallback validation draft is in its life cycle. */
public enum FallbackValidationDraftStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    FallbackValidationDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
