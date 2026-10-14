package com.acme.finance.regreport.submission.allocation;

/** Where a submission assignment is in its life cycle. */
public enum SubmissionAssignmentStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SubmissionAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
