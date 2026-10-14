package com.acme.finance.taxops.withholding.template;

public final class WithholdingTemplates {
    private WithholdingTemplates() {}

    /** Starts a withholding template in status draft. */
    public static WithholdingTemplate newWithholdingTemplate(String code, String name) {
        return new WithholdingTemplate(code, name, "", "", 0.0, 0.0, 0.0, WithholdingTemplateStatus.DRAFT);
    }
}
