package com.acme.finance.closeops.consolidation.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled consolidation quota. */
public record ScheduledConsolidationQuotaValidator(List<ScheduledConsolidationQuotaRule> rules) {
    public List<String> validate(ScheduledConsolidationQuota item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledConsolidationQuotaRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledConsolidationQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledConsolidationQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledConsolidationQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
