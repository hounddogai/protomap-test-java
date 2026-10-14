package com.acme.finance.regreport.submission.summary;

/** Where a submission summary is in its life cycle. */
public enum SubmissionSummaryStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SubmissionSummaryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
