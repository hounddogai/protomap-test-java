package com.acme.finance.regreport.submission.milestone;

/** Where a submission template is in its life cycle. */
public enum SubmissionTemplateStatus {
    DRAFT("draft"),
    PENDING("pending"),
    ACTIVE("active"),
    SUSPENDED("suspended"),
    CLOSED("closed");

    private final String wire;

    SubmissionTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
