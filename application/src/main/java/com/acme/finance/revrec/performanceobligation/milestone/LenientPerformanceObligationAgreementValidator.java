package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient performance obligation agreement. */
public record LenientPerformanceObligationAgreementValidator(List<LenientPerformanceObligationAgreementRule> rules) {
    public List<String> validate(LenientPerformanceObligationAgreement item) {
        List<String> problems = new ArrayList<>();
        for (LenientPerformanceObligationAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientPerformanceObligationAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientPerformanceObligationAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientPerformanceObligationAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
