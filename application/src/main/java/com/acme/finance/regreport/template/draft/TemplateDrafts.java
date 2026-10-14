package com.acme.finance.regreport.template.draft;

public final class TemplateDrafts {
    private TemplateDrafts() {}

    /** Starts a template draft in status requested. */
    public static TemplateDraft newTemplateDraft(String code, String title) {
        return new TemplateDraft(code, title, 0.0, "", "", 0, "", "", TemplateDraftStatus.REQUESTED);
    }
}
