package com.acme.finance.cashmgmt.liquidity.mapping;

/** Where a liquidity agreement is in its life cycle. */
public enum LiquidityAgreementStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LiquidityAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
