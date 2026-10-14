package com.acme.finance.credit.exposure.entry;

/** Where a adaptive exposure entry is in its life cycle. */
public enum AdaptiveExposureEntryStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    AdaptiveExposureEntryStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
