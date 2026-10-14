package com.acme.finance.revrec.schedule.pendingschedulebatch;

/** Where a batched schedule claim is in its life cycle. */
public enum BatchedScheduleClaimStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    BatchedScheduleClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
