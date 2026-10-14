package com.acme.finance.closeops.reconciliation.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal reconciliation override. */
public record SeasonalReconciliationOverrideValidator(List<SeasonalReconciliationOverrideRule> rules) {
    public List<String> validate(SeasonalReconciliationOverride item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalReconciliationOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalReconciliationOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalReconciliationOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalReconciliationOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
