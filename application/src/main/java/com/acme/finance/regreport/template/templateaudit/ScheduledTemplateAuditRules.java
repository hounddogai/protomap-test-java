package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledTemplateAuditRules {
    private ScheduledTemplateAuditRules() {}

    public static ScheduledTemplateAuditValidator defaultScheduledTemplateAuditValidator() {
        return new ScheduledTemplateAuditValidator(
                new ArrayList<>(List.of(
                        new ScheduledTemplateAuditCodePrefixRule("Q"),
                        new ScheduledTemplateAuditLabelLengthRule(120),
                        new ScheduledTemplateAuditApprovalLimitRangeRule(2.7, 975.3),
                        new ScheduledTemplateAuditRequiredNameRule("scheduled template audit needs an entry"),
                        new ScheduledTemplateAuditMaximumRangeRule(6.2, 793.6),
                        new ScheduledTemplateAuditRequiredLabelRule("scheduled template audit needs a value"))));
    }
}
