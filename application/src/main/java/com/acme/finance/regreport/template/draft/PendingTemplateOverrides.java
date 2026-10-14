package com.acme.finance.regreport.template.draft;

public final class PendingTemplateOverrides {
    private PendingTemplateOverrides() {}

    /** Starts a pending template override in status created. */
    public static PendingTemplateOverride newPendingTemplateOverride(String code, String title) {
        return new PendingTemplateOverride(code, title, 0, false, 0.0, PendingTemplateOverrideStatus.CREATED);
    }
}
