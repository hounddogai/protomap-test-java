package com.acme.finance.credit.limitbreach.checkpoint;

/** Where a limit breach assignment is in its life cycle. */
public enum LimitBreachAssignmentStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LimitBreachAssignmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
