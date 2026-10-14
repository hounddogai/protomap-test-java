package com.acme.finance.regreport.submission.profile;

/** Where a seasonal submission batch is in its life cycle. */
public enum SeasonalSubmissionBatchStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SeasonalSubmissionBatchStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
