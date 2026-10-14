package com.acme.finance.closeops.consolidation.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a consolidation bundle. */
public record ConsolidationBundleValidator(List<ConsolidationBundleRule> rules) {
    public List<String> validate(ConsolidationBundle item) {
        List<String> problems = new ArrayList<>();
        for (ConsolidationBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ConsolidationBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ConsolidationBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ConsolidationBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
