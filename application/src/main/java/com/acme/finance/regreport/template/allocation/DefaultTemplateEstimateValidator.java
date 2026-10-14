package com.acme.finance.regreport.template.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default template estimate. */
public record DefaultTemplateEstimateValidator(List<DefaultTemplateEstimateRule> rules) {
    public List<String> validate(DefaultTemplateEstimate item) {
        List<String> problems = new ArrayList<>();
        for (DefaultTemplateEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultTemplateEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultTemplateEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultTemplateEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
