package com.acme.finance.regreport.template.manifest;

public final class FallbackTemplateManifests {
    private FallbackTemplateManifests() {}

    /** Starts a fallback template manifest in status proposed. */
    public static FallbackTemplateManifest newFallbackTemplateManifest(String code, String label) {
        return new FallbackTemplateManifest(code, label, 0, "", "", false, "", FallbackTemplateManifestStatus.PROPOSED);
    }
}
