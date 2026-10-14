package com.acme.finance.closeops.consolidation.consolidationprofile;

/** Where a regional consolidation preference is in its life cycle. */
public enum RegionalConsolidationPreferenceStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    RegionalConsolidationPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
