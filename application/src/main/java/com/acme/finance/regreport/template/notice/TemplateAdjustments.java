package com.acme.finance.regreport.template.notice;

public final class TemplateAdjustments {
    private TemplateAdjustments() {}

    /** Starts a template adjustment in status draft. */
    public static TemplateAdjustment newTemplateAdjustment(String code, String name) {
        return new TemplateAdjustment(code, name, "", 0.0, false, 0.0, TemplateAdjustmentStatus.DRAFT);
    }
}
