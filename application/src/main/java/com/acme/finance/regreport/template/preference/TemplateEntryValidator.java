package com.acme.finance.regreport.template.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a template entry. */
public record TemplateEntryValidator(List<TemplateEntryRule> rules) {
    public List<String> validate(TemplateEntry item) {
        List<String> problems = new ArrayList<>();
        for (TemplateEntryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TemplateEntry item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TemplateEntry> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TemplateEntry item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
