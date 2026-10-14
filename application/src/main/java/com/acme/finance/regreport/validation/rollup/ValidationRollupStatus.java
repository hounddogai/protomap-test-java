package com.acme.finance.regreport.validation.rollup;

/** Where a validation rollup is in its life cycle. */
public enum ValidationRollupStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ValidationRollupStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
