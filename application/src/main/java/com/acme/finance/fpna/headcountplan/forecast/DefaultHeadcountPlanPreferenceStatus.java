package com.acme.finance.fpna.headcountplan.forecast;

/** Where a default headcount plan preference is in its life cycle. */
public enum DefaultHeadcountPlanPreferenceStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    DefaultHeadcountPlanPreferenceStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
