package com.acme.finance.closeops.accrual.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive accrual entry. */
public record AdaptiveAccrualEntryValidator(List<AdaptiveAccrualEntryRule> rules) {
    public List<String> validate(AdaptiveAccrualEntry item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveAccrualEntryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveAccrualEntry item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveAccrualEntry> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveAccrualEntry item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
