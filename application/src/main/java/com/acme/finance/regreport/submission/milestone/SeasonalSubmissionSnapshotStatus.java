package com.acme.finance.regreport.submission.milestone;

/** Where a seasonal submission snapshot is in its life cycle. */
public enum SeasonalSubmissionSnapshotStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SeasonalSubmissionSnapshotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
