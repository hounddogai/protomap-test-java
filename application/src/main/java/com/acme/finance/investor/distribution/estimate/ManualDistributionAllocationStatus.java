package com.acme.finance.investor.distribution.estimate;

/** Where a manual distribution allocation is in its life cycle. */
public enum ManualDistributionAllocationStatus {
    IDLE("idle"),
    WARMING("warming"),
    READY("ready"),
    DRAINING("draining"),
    STOPPED("stopped");

    private final String wire;

    ManualDistributionAllocationStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
