package com.acme.finance.regreport.submission.submissionadjustment;

/** Where a submission quota is in its life cycle. */
public enum SubmissionQuotaStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SubmissionQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
