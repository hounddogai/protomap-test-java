package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a consolidation adjustment. */
public record ConsolidationAdjustmentValidator(List<ConsolidationAdjustmentRule> rules) {
    public List<String> validate(ConsolidationAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (ConsolidationAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ConsolidationAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ConsolidationAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ConsolidationAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
