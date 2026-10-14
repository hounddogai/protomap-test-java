package com.acme.finance.regreport.validation.claim;

/** Where a fallback validation snapshot is in its life cycle. */
public enum FallbackValidationSnapshotStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    FallbackValidationSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
