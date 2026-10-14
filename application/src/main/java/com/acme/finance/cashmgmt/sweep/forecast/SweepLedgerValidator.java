package com.acme.finance.cashmgmt.sweep.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a sweep ledger. */
public record SweepLedgerValidator(List<SweepLedgerRule> rules) {
    public List<String> validate(SweepLedger item) {
        List<String> problems = new ArrayList<>();
        for (SweepLedgerRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SweepLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SweepLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SweepLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
