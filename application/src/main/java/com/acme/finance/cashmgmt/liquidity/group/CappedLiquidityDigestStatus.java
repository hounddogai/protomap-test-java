package com.acme.finance.cashmgmt.liquidity.group;

/** Where a capped liquidity digest is in its life cycle. */
public enum CappedLiquidityDigestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CappedLiquidityDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
