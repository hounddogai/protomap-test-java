package com.acme.finance.regreport.template.policy;

public final class PendingTemplateDrafts {
    private PendingTemplateDrafts() {}

    /** Starts a pending template draft in status created. */
    public static PendingTemplateDraft newPendingTemplateDraft(String code, String title) {
        return new PendingTemplateDraft(code, title, "", "", "", 0.0, PendingTemplateDraftStatus.CREATED);
    }
}
