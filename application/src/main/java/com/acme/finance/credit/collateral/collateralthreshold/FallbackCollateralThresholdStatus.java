package com.acme.finance.credit.collateral.collateralthreshold;

/** Where a fallback collateral threshold is in its life cycle. */
public enum FallbackCollateralThresholdStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    FallbackCollateralThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
