package com.acme.finance.regreport.template.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a template threshold. */
public record TemplateThresholdValidator(List<TemplateThresholdRule> rules) {
    public List<String> validate(TemplateThreshold item) {
        List<String> problems = new ArrayList<>();
        for (TemplateThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TemplateThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TemplateThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TemplateThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
