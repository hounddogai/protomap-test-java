package com.acme.finance.regreport.template.templateaudit;

import java.util.List;

/** A rule a scheduled template audit must pass. Check returns its problems, or none. */
public interface ScheduledTemplateAuditRule {
    List<String> check(ScheduledTemplateAudit item);
}
