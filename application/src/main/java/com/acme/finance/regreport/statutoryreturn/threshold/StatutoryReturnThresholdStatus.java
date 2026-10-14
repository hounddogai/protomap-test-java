package com.acme.finance.regreport.statutoryreturn.threshold;

/** Where a statutory return threshold is in its life cycle. */
public enum StatutoryReturnThresholdStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    StatutoryReturnThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
