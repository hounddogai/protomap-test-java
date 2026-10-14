package com.acme.finance.regreport.validation.digest;

/** Where a legacy validation digest is in its life cycle. */
public enum LegacyValidationDigestStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    LegacyValidationDigestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
