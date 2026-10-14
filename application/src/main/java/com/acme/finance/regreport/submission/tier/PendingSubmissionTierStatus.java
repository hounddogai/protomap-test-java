package com.acme.finance.regreport.submission.tier;

/** Where a pending submission tier is in its life cycle. */
public enum PendingSubmissionTierStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PendingSubmissionTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
