package com.acme.finance.taxops.nexus.estimate;

/** Where a global nexus estimate is in its life cycle. */
public enum GlobalNexusEstimateStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    GlobalNexusEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
