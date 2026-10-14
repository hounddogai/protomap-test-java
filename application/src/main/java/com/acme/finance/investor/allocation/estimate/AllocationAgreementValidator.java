package com.acme.finance.investor.allocation.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a allocation agreement. */
public record AllocationAgreementValidator(List<AllocationAgreementRule> rules) {
    public List<String> validate(AllocationAgreement item) {
        List<String> problems = new ArrayList<>();
        for (AllocationAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AllocationAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AllocationAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AllocationAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
