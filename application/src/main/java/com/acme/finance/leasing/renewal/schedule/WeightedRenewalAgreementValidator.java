package com.acme.finance.leasing.renewal.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted renewal agreement. */
public record WeightedRenewalAgreementValidator(List<WeightedRenewalAgreementRule> rules) {
    public List<String> validate(WeightedRenewalAgreement item) {
        List<String> problems = new ArrayList<>();
        for (WeightedRenewalAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedRenewalAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedRenewalAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedRenewalAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
