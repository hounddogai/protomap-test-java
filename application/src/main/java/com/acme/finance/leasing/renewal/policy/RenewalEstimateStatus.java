package com.acme.finance.leasing.renewal.policy;

/** Where a renewal estimate is in its life cycle. */
public enum RenewalEstimateStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    RenewalEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
