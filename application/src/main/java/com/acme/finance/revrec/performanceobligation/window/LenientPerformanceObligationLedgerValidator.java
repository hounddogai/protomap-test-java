package com.acme.finance.revrec.performanceobligation.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient performance obligation ledger. */
public record LenientPerformanceObligationLedgerValidator(List<LenientPerformanceObligationLedgerRule> rules) {
    public List<String> validate(LenientPerformanceObligationLedger item) {
        List<String> problems = new ArrayList<>();
        for (LenientPerformanceObligationLedgerRule rule : rules) {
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

    public void requireValid(LenientPerformanceObligationLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientPerformanceObligationLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientPerformanceObligationLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
