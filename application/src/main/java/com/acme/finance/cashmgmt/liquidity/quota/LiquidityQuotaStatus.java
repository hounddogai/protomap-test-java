package com.acme.finance.cashmgmt.liquidity.quota;

/** Where a liquidity quota is in its life cycle. */
public enum LiquidityQuotaStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LiquidityQuotaStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
