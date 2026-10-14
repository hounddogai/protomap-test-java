package com.acme.finance.credit.collateral.baseline;

/** Where a collateral baseline is in its life cycle. */
public enum CollateralBaselineStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CollateralBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
