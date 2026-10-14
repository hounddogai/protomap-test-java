package com.acme.finance.investor.allocation.allocationwindow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched allocation agreement. */
public record BatchedAllocationAgreementValidator(List<BatchedAllocationAgreementRule> rules) {
    public List<String> validate(BatchedAllocationAgreement item) {
        List<String> problems = new ArrayList<>();
        for (BatchedAllocationAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedAllocationAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedAllocationAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedAllocationAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
