package com.acme.finance.regreport.validation.validationmapping;

/** Where a seasonal validation digest is in its life cycle. */
public enum SeasonalValidationDigestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    SeasonalValidationDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
