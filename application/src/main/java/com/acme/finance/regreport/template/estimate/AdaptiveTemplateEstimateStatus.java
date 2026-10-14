package com.acme.finance.regreport.template.estimate;

/** Where a adaptive template estimate is in its life cycle. */
public enum AdaptiveTemplateEstimateStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    AdaptiveTemplateEstimateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
