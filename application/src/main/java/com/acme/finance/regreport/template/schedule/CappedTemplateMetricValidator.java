package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped template metric. */
public record CappedTemplateMetricValidator(List<CappedTemplateMetricRule> rules) {
    public List<String> validate(CappedTemplateMetric item) {
        List<String> problems = new ArrayList<>();
        for (CappedTemplateMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedTemplateMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedTemplateMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedTemplateMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
