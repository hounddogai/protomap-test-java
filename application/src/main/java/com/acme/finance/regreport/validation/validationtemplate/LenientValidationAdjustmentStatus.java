package com.acme.finance.regreport.validation.validationtemplate;

/** Where a lenient validation adjustment is in its life cycle. */
public enum LenientValidationAdjustmentStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LenientValidationAdjustmentStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
