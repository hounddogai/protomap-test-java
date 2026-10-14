package com.acme.finance.regreport.filing.filingcheckpoint;

/** Where a scheduled filing checkpoint is in its life cycle. */
public enum ScheduledFilingCheckpointStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    ScheduledFilingCheckpointStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
