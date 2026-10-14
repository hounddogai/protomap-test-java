package com.acme.finance.regreport.template.templateaudit;

public final class ScheduledTemplateAudits {
    private ScheduledTemplateAudits() {}

    /** Starts a scheduled template audit in status open. */
    public static ScheduledTemplateAudit newScheduledTemplateAudit(String code, String label) {
        return new ScheduledTemplateAudit(code, label, "", 0.0, false, 0.0, "", 0.0, ScheduledTemplateAuditStatus.OPEN);
    }
}
