package com.acme.finance.regreport.template.templateaudit;

/** One step of the scheduled template audit calculation. */
public interface ScheduledTemplateAuditFactor {
    String describe();

    double adjust(ScheduledTemplateAudit item, double value);
}
