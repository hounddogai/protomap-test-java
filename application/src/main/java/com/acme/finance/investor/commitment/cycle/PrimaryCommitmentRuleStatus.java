package com.acme.finance.investor.commitment.cycle;

/** Where a primary commitment rule is in its life cycle. */
public enum PrimaryCommitmentRuleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    PrimaryCommitmentRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
