package com.acme.finance.regreport.template.preference;

public final class TemplateEntries {
    private TemplateEntries() {}

    /** Starts a template entry in status requested. */
    public static TemplateEntry newTemplateEntry(String code, String label) {
        return new TemplateEntry(code, label, 0.0, 0, "", 0.0, TemplateEntryStatus.REQUESTED);
    }
}
