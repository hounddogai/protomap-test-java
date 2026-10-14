package com.acme.finance.regreport.submission.summary;

/** Where a default submission rollup is in its life cycle. */
public enum DefaultSubmissionRollupStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    DefaultSubmissionRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
