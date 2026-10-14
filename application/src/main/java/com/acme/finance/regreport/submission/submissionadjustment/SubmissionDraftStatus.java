package com.acme.finance.regreport.submission.submissionadjustment;

/** Where a submission draft is in its life cycle. */
public enum SubmissionDraftStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SubmissionDraftStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
