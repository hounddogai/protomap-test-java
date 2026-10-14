package com.acme.finance.closeops.journal.journalpolicy;

/** Where a weighted journal policy is in its life cycle. */
public enum WeightedJournalPolicyStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    WeightedJournalPolicyStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
