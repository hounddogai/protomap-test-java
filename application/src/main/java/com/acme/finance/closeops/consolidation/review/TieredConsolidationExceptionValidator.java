package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered consolidation exception. */
public record TieredConsolidationExceptionValidator(List<TieredConsolidationExceptionRule> rules) {
    public List<String> validate(TieredConsolidationException item) {
        List<String> problems = new ArrayList<>();
        for (TieredConsolidationExceptionRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredConsolidationException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredConsolidationException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredConsolidationException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
