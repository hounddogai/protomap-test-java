package com.acme.finance.regreport.template.templatemanifest;

public final class TemplatePolicies {
    private TemplatePolicies() {}

    /** Starts a template policy in status planned. */
    public static TemplatePolicy newTemplatePolicy(String code, String name) {
        return new TemplatePolicy(code, name, "", false, 0.0, "", 0.0, 0.0, 0, TemplatePolicyStatus.PLANNED);
    }
}
