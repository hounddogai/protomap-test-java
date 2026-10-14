package com.acme.finance.regreport.template.audit;

import java.util.List;

/** A rule a template audit must pass. Check returns its problems, or none. */
public interface TemplateAuditRule {
    List<String> check(TemplateAudit item);
}
