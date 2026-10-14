package com.acme.finance.regreport.template.exception;

public final class RegionalTemplateDigests {
    private RegionalTemplateDigests() {}

    /** Starts a regional template digest in status draft. */
    public static RegionalTemplateDigest newRegionalTemplateDigest(String code, String title) {
        return new RegionalTemplateDigest(
                code,
                title,
                "",
                "",
                0,
                0.0,
                0,
                "",
                0,
                0,
                0.0,
                RegionalTemplateDigestStatus.DRAFT);
    }
}
