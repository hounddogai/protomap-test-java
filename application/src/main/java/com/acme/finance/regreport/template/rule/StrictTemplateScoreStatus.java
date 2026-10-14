package com.acme.finance.regreport.template.rule;

/** Where a strict template score is in its life cycle. */
public enum StrictTemplateScoreStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    StrictTemplateScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
