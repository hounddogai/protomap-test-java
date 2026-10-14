package com.acme.finance.credit.collateral.target;

/** Where a seasonal collateral score is in its life cycle. */
public enum SeasonalCollateralScoreStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SeasonalCollateralScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
