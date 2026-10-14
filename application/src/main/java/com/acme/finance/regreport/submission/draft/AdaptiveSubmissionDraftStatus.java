package com.acme.finance.regreport.submission.draft;

/** Where a adaptive submission draft is in its life cycle. */
public enum AdaptiveSubmissionDraftStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    AdaptiveSubmissionDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
