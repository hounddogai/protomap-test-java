package com.acme.finance.credit.exposure.claim;

/** Where a exposure claim is in its life cycle. */
public enum ExposureClaimStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ExposureClaimStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
