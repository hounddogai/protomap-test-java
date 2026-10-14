package com.acme.finance.regreport.template.audit;

/** Where a template audit is in its life cycle. */
public enum TemplateAuditStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    TemplateAuditStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
