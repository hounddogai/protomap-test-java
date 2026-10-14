package com.acme.finance.credit.limitbreach.breachgroup;

/** Where a tiered limit breach group is in its life cycle. */
public enum TieredLimitBreachGroupStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    TieredLimitBreachGroupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
