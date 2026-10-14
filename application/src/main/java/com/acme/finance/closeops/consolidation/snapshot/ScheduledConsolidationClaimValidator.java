package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled consolidation claim. */
public record ScheduledConsolidationClaimValidator(List<ScheduledConsolidationClaimRule> rules) {
    public List<String> validate(ScheduledConsolidationClaim item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledConsolidationClaimRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(ScheduledConsolidationClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledConsolidationClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledConsolidationClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
