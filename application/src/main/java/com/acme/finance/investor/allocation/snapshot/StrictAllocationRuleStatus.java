package com.acme.finance.investor.allocation.snapshot;

/** Where a strict allocation rule is in its life cycle. */
public enum StrictAllocationRuleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    StrictAllocationRuleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
