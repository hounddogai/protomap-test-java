package com.acme.finance.taxops.withholding.slot;

/** Where a withholding estimate is in its life cycle. */
public enum WithholdingEstimateStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    WithholdingEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
