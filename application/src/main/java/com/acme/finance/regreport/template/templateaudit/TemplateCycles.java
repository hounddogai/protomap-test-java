package com.acme.finance.regreport.template.templateaudit;

public final class TemplateCycles {
    private TemplateCycles() {}

    /** Starts a template cycle in status created. */
    public static TemplateCycle newTemplateCycle(String code, String title) {
        return new TemplateCycle(code, title, 0, "", 0, "", TemplateCycleStatus.CREATED);
    }
}
