package com.acme.finance.regreport.template.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a template estimate. */
public record TemplateEstimateValidator(List<TemplateEstimateRule> rules) {
    public List<String> validate(TemplateEstimate item) {
        List<String> problems = new ArrayList<>();
        for (TemplateEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TemplateEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TemplateEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TemplateEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
