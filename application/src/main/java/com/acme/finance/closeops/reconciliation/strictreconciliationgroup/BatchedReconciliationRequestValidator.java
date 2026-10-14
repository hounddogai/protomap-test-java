package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched reconciliation request. */
public record BatchedReconciliationRequestValidator(List<BatchedReconciliationRequestRule> rules) {
    public List<String> validate(BatchedReconciliationRequest item) {
        List<String> problems = new ArrayList<>();
        for (BatchedReconciliationRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedReconciliationRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedReconciliationRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedReconciliationRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
