package com.acme.finance.credit.limitbreach.breachagreement;

/** Where a batched limit breach adjustment is in its life cycle. */
public enum BatchedLimitBreachAdjustmentStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    BatchedLimitBreachAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
