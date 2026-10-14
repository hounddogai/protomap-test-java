package com.acme.finance.regreport.template.templatenotice;

public final class DefaultTemplateAdjustments {
    private DefaultTemplateAdjustments() {}

    /** Starts a default template adjustment in status draft. */
    public static DefaultTemplateAdjustment newDefaultTemplateAdjustment(String code, String name) {
        return new DefaultTemplateAdjustment(
                code,
                name,
                "",
                "",
                "",
                0,
                "",
                0,
                "",
                0,
                DefaultTemplateAdjustmentStatus.DRAFT);
    }
}
