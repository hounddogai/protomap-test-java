package com.acme.finance.credit.collateral.collateralestimate;

/** Where a collateral slot is in its life cycle. */
public enum CollateralSlotStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    CollateralSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
