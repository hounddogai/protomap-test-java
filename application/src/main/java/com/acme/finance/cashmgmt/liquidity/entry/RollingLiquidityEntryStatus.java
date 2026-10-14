package com.acme.finance.cashmgmt.liquidity.entry;

/** Where a rolling liquidity entry is in its life cycle. */
public enum RollingLiquidityEntryStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RollingLiquidityEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
