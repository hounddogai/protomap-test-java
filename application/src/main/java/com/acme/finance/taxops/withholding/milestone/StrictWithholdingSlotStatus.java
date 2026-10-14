package com.acme.finance.taxops.withholding.milestone;

/** Where a strict withholding slot is in its life cycle. */
public enum StrictWithholdingSlotStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    StrictWithholdingSlotStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
