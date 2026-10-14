package com.acme.finance.investor.capitalcall.window;

/** Where a capital call threshold is in its life cycle. */
public enum CapitalCallThresholdStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    CapitalCallThresholdStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
