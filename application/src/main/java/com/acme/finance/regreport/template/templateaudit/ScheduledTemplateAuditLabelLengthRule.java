package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;
import java.util.List;

public record ScheduledTemplateAuditLabelLengthRule(int maxLength) implements ScheduledTemplateAuditRule {
    @Override
    public List<String> check(ScheduledTemplateAudit item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
