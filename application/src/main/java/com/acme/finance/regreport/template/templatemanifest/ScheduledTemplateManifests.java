package com.acme.finance.regreport.template.templatemanifest;

public final class ScheduledTemplateManifests {
    private ScheduledTemplateManifests() {}

    /** Starts a scheduled template manifest in status new. */
    public static ScheduledTemplateManifest newScheduledTemplateManifest(String code, String title) {
        return new ScheduledTemplateManifest(
                code,
                title,
                "",
                false,
                false,
                "",
                0,
                0,
                "",
                "",
                ScheduledTemplateManifestStatus.NEW);
    }
}
