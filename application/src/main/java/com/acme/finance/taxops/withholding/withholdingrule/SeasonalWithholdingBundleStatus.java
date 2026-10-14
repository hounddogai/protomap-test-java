package com.acme.finance.taxops.withholding.withholdingrule;

/** Where a seasonal withholding bundle is in its life cycle. */
public enum SeasonalWithholdingBundleStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SeasonalWithholdingBundleStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
