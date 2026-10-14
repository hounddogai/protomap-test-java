package com.acme.finance.regreport.template.notice;

public final class TemplateSnapshots {
    private TemplateSnapshots() {}

    /** Starts a template snapshot in status proposed. */
    public static TemplateSnapshot newTemplateSnapshot(String code, String title) {
        return new TemplateSnapshot(code, title, 0, 0.0, "", "", 0.0, 0.0, "", 0.0, TemplateSnapshotStatus.PROPOSED);
    }
}
