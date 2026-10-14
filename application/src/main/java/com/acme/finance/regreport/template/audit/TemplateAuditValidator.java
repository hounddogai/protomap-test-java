package com.acme.finance.regreport.template.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a template audit. */
public record TemplateAuditValidator(List<TemplateAuditRule> rules) {
    public List<String> validate(TemplateAudit item) {
        List<String> problems = new ArrayList<>();
        for (TemplateAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TemplateAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TemplateAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TemplateAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
