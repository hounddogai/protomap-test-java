package com.acme.finance.credit.collateral.collateralcycle;

/** Where a adaptive collateral claim is in its life cycle. */
public enum AdaptiveCollateralClaimStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    AdaptiveCollateralClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
