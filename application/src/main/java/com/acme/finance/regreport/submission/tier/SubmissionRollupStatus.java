package com.acme.finance.regreport.submission.tier;

/** Where a submission rollup is in its life cycle. */
public enum SubmissionRollupStatus {
    CREATED("created"),
    VALIDATED("validated"),
    PUBLISHED("published"),
    RETIRED("retired");

    private final String wire;

    SubmissionRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
