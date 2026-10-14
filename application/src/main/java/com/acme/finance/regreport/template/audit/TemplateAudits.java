package com.acme.finance.regreport.template.audit;

public final class TemplateAudits {
    private TemplateAudits() {}

    /** Starts a template audit in status new. */
    public static TemplateAudit newTemplateAudit(String code, String name) {
        return new TemplateAudit(code, name, 0.0, 0, 0, "", TemplateAuditStatus.NEW);
    }
}
