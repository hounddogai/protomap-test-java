package com.acme.finance.spendctl.spendlimit.limitrule;

/** Where a batched spend limit slot is in its life cycle. */
public enum BatchedSpendLimitSlotStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    BatchedSpendLimitSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
