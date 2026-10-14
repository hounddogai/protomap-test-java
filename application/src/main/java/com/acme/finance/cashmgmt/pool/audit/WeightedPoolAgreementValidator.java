package com.acme.finance.cashmgmt.pool.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted pool agreement. */
public record WeightedPoolAgreementValidator(List<WeightedPoolAgreementRule> rules) {
    public List<String> validate(WeightedPoolAgreement item) {
        List<String> problems = new ArrayList<>();
        for (WeightedPoolAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedPoolAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedPoolAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedPoolAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
