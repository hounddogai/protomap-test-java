package com.acme.finance.cashmgmt.liquidity.entry;

/** Where a scheduled liquidity rollup is in its life cycle. */
public enum ScheduledLiquidityRollupStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ScheduledLiquidityRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
