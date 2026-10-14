package com.acme.finance.investor.nav.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback nav template. */
public record FallbackNavTemplateValidator(List<FallbackNavTemplateRule> rules) {
    public List<String> validate(FallbackNavTemplate item) {
        List<String> problems = new ArrayList<>();
        for (FallbackNavTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackNavTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackNavTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackNavTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
