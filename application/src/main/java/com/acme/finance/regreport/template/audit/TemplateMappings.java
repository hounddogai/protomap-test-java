package com.acme.finance.regreport.template.audit;

public final class TemplateMappings {
    private TemplateMappings() {}

    /** Starts a template mapping in status requested. */
    public static TemplateMapping newTemplateMapping(String code, String name) {
        return new TemplateMapping(code, name, "", "", "", 0, TemplateMappingStatus.REQUESTED);
    }
}
