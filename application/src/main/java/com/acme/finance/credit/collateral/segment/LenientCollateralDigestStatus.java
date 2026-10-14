package com.acme.finance.credit.collateral.segment;

/** Where a lenient collateral digest is in its life cycle. */
public enum LenientCollateralDigestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LenientCollateralDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
