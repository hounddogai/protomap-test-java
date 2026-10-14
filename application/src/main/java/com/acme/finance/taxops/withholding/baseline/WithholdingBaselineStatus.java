package com.acme.finance.taxops.withholding.baseline;

/** Where a withholding baseline is in its life cycle. */
public enum WithholdingBaselineStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    WithholdingBaselineStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
