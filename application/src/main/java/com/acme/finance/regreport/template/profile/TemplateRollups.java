package com.acme.finance.regreport.template.profile;

public final class TemplateRollups {
    private TemplateRollups() {}

    /** Starts a template rollup in status proposed. */
    public static TemplateRollup newTemplateRollup(String code, String label) {
        return new TemplateRollup(code, label, "", 0, 0, 0, "", 0.0, "", 0, 0, TemplateRollupStatus.PROPOSED);
    }
}
