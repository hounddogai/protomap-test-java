package com.acme.finance.cashmgmt.sweep.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a sweep template. */
public record SweepTemplateValidator(List<SweepTemplateRule> rules) {
    public List<String> validate(SweepTemplate item) {
        List<String> problems = new ArrayList<>();
        for (SweepTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SweepTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SweepTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SweepTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
