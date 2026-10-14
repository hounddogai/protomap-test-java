package com.acme.finance.regreport.template.preference;

public final class TemplatePreferences {
    private TemplatePreferences() {}

    /** Starts a template preference in status created. */
    public static TemplatePreference newTemplatePreference(String code, String title) {
        return new TemplatePreference(code, title, "", 0, "", "", TemplatePreferenceStatus.CREATED);
    }
}
