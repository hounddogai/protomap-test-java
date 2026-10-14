package com.acme.finance.fpna.scenario.bundle;

/** Where a fallback scenario template is in its life cycle. */
public enum FallbackScenarioTemplateStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    FallbackScenarioTemplateStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
