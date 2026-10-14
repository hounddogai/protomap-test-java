package com.acme.finance.regreport.template.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive template estimate. */
public record AdaptiveTemplateEstimateValidator(List<AdaptiveTemplateEstimateRule> rules) {
    public List<String> validate(AdaptiveTemplateEstimate item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveTemplateEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveTemplateEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveTemplateEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveTemplateEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
