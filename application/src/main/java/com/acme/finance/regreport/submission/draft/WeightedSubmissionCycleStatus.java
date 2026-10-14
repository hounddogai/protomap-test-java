package com.acme.finance.regreport.submission.draft;

/** Where a weighted submission cycle is in its life cycle. */
public enum WeightedSubmissionCycleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    WeightedSubmissionCycleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
