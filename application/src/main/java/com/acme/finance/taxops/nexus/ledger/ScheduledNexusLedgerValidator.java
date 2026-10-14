package com.acme.finance.taxops.nexus.ledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled nexus ledger. */
public record ScheduledNexusLedgerValidator(List<ScheduledNexusLedgerRule> rules) {
    public List<String> validate(ScheduledNexusLedger item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledNexusLedgerRule rule : rules) {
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

    public void requireValid(ScheduledNexusLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledNexusLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledNexusLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
