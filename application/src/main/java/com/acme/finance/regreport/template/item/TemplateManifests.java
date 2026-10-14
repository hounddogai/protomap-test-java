package com.acme.finance.regreport.template.item;

public final class TemplateManifests {
    private TemplateManifests() {}

    /** Starts a template manifest in status draft. */
    public static TemplateManifest newTemplateManifest(String code, String title) {
        return new TemplateManifest(code, title, 0.0, 0.0, false, TemplateManifestStatus.DRAFT);
    }
}
