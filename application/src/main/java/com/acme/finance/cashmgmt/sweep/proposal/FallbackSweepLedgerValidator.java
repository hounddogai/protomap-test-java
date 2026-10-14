package com.acme.finance.cashmgmt.sweep.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback sweep ledger. */
public record FallbackSweepLedgerValidator(List<FallbackSweepLedgerRule> rules) {
    public List<String> validate(FallbackSweepLedger item) {
        List<String> problems = new ArrayList<>();
        for (FallbackSweepLedgerRule rule : rules) {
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

    public void requireValid(FallbackSweepLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackSweepLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackSweepLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
