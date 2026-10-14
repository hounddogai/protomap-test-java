package com.acme.finance.regreport.template.templatemanifest;

/** Where a scheduled template manifest is in its life cycle. */
public enum ScheduledTemplateManifestStatus {
    NEW("new"),
    QUEUED("queued"),
    RUNNING("running"),
    DONE("done"),
    FAILED("failed");

    private final String wire;

    ScheduledTemplateManifestStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
