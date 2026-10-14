package com.acme.finance.taxops.filing.forecast;

/** Where a seasonal filing manifest is in its life cycle. */
public enum SeasonalFilingManifestStatus {
    PROPOSED("proposed"),
    APPROVED("approved"),
    REJECTED("rejected"),
    WITHDRAWN("withdrawn");

    private final String wire;

    SeasonalFilingManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
