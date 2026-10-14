package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered consolidation rule. */
public record TieredConsolidationRuleValidator(List<TieredConsolidationRuleRule> rules) {
    public List<String> validate(TieredConsolidationRule item) {
        List<String> problems = new ArrayList<>();
        for (TieredConsolidationRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredConsolidationRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredConsolidationRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredConsolidationRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
