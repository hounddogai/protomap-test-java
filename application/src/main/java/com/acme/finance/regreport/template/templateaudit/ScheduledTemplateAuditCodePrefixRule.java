package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ScheduledTemplateAuditCodePrefixRule(String prefix) implements ScheduledTemplateAuditRule {
    @Override
    public List<String> check(ScheduledTemplateAudit item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
