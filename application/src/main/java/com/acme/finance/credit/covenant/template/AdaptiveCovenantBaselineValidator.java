package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive covenant baseline. */
public record AdaptiveCovenantBaselineValidator(List<AdaptiveCovenantBaselineRule> rules) {
    public List<String> validate(AdaptiveCovenantBaseline item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveCovenantBaselineRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveCovenantBaseline item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveCovenantBaseline> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveCovenantBaseline item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
