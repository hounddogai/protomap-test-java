package com.acme.finance.regreport.template.plan;

public final class TemplateDigests {
    private TemplateDigests() {}

    /** Starts a template digest in status planned. */
    public static TemplateDigest newTemplateDigest(String code, String name) {
        return new TemplateDigest(code, name, 0.0, 0, "", TemplateDigestStatus.PLANNED);
    }
}
