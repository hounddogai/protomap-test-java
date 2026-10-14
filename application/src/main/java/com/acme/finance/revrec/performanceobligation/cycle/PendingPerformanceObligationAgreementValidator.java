package com.acme.finance.revrec.performanceobligation.cycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending performance obligation agreement. */
public record PendingPerformanceObligationAgreementValidator(List<PendingPerformanceObligationAgreementRule> rules) {
    public List<String> validate(PendingPerformanceObligationAgreement item) {
        List<String> problems = new ArrayList<>();
        for (PendingPerformanceObligationAgreementRule rule : rules) {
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

    public void requireValid(PendingPerformanceObligationAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingPerformanceObligationAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingPerformanceObligationAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
