package com.acme.finance.regreport.template.audit;

/** Where a template tier is in its life cycle. */
public enum TemplateTierStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TemplateTierStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
