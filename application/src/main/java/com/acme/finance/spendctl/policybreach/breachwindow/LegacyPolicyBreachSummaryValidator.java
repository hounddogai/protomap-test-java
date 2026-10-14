package com.acme.finance.spendctl.policybreach.breachwindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy policy breach summary. */
public record LegacyPolicyBreachSummaryValidator(List<LegacyPolicyBreachSummaryRule> rules) {
    public List<String> validate(LegacyPolicyBreachSummary item) {
        List<String> problems = new ArrayList<>();
        for (LegacyPolicyBreachSummaryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyPolicyBreachSummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyPolicyBreachSummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyPolicyBreachSummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
