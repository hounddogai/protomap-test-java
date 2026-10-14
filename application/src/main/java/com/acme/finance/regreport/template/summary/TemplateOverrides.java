package com.acme.finance.regreport.template.summary;

public final class TemplateOverrides {
    private TemplateOverrides() {}

    /** Starts a template override in status created. */
    public static TemplateOverride newTemplateOverride(String code, String label) {
        return new TemplateOverride(code, label, "", 0, false, 0.0, TemplateOverrideStatus.CREATED);
    }
}
