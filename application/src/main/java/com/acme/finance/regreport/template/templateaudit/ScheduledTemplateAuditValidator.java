package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled template audit. */
public record ScheduledTemplateAuditValidator(List<ScheduledTemplateAuditRule> rules) {
    public List<String> validate(ScheduledTemplateAudit item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledTemplateAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledTemplateAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledTemplateAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledTemplateAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
