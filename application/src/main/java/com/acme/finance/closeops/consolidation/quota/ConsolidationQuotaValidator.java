package com.acme.finance.closeops.consolidation.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a consolidation quota. */
public record ConsolidationQuotaValidator(List<ConsolidationQuotaRule> rules) {
    public List<String> validate(ConsolidationQuota item) {
        List<String> problems = new ArrayList<>();
        for (ConsolidationQuotaRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ConsolidationQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ConsolidationQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ConsolidationQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
