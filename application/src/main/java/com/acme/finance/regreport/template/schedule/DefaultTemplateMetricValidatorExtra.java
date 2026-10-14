package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default template metric. */
public record DefaultTemplateMetricValidatorExtra(List<DefaultTemplateMetricRule> rules) {
    public List<String> validate(DefaultTemplateMetric item) {
        List<String> problems = new ArrayList<>();
        for (DefaultTemplateMetricRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultTemplateMetric item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultTemplateMetric> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultTemplateMetric item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
