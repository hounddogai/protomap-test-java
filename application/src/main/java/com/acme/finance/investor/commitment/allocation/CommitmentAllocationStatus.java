package com.acme.finance.investor.commitment.allocation;

/** Where a commitment allocation is in its life cycle. */
public enum CommitmentAllocationStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CommitmentAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
