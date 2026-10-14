package com.acme.finance.regreport.template.profile;

public final class TemplateProfiles {
    private TemplateProfiles() {}

    /** Starts a template profile in status planned. */
    public static TemplateProfile newTemplateProfile(String code, String title) {
        return new TemplateProfile(code, title, 0, 0.0, 0, false, 0.0, 0, 0.0, TemplateProfileStatus.PLANNED);
    }
}
