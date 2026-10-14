package com.acme.finance.investor.nav.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered nav threshold. */
public record TieredNavThresholdValidator(List<TieredNavThresholdRule> rules) {
    public List<String> validate(TieredNavThreshold item) {
        List<String> problems = new ArrayList<>();
        for (TieredNavThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredNavThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredNavThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredNavThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
