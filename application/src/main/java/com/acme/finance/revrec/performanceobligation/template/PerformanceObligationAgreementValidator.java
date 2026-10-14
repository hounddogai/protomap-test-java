package com.acme.finance.revrec.performanceobligation.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a performance obligation agreement. */
public record PerformanceObligationAgreementValidator(List<PerformanceObligationAgreementRule> rules) {
    public List<String> validate(PerformanceObligationAgreement item) {
        List<String> problems = new ArrayList<>();
        for (PerformanceObligationAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PerformanceObligationAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PerformanceObligationAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PerformanceObligationAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
