package com.acme.finance.regreport.template.preference;

public final class TemplateThresholds {
    private TemplateThresholds() {}

    /** Starts a template threshold in status requested. */
    public static TemplateThreshold newTemplateThreshold(String code, String name) {
        return new TemplateThreshold(code, name, 0, "", 0.0, 0, "", TemplateThresholdStatus.REQUESTED);
    }
}
