package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global performance obligation agreement. */
public record GlobalPerformanceObligationAgreementValidator(List<GlobalPerformanceObligationAgreementRule> rules) {
    public List<String> validate(GlobalPerformanceObligationAgreement item) {
        List<String> problems = new ArrayList<>();
        for (GlobalPerformanceObligationAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalPerformanceObligationAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalPerformanceObligationAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalPerformanceObligationAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
