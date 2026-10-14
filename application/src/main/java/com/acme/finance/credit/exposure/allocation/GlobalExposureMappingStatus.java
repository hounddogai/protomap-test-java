package com.acme.finance.credit.exposure.allocation;

/** Where a global exposure mapping is in its life cycle. */
public enum GlobalExposureMappingStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    GlobalExposureMappingStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
