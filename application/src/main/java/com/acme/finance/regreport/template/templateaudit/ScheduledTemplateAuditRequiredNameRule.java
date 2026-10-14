package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTemplateAuditRequiredNameRule(String message) implements ScheduledTemplateAuditRule {
    @Override
    public List<String> check(ScheduledTemplateAudit item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
