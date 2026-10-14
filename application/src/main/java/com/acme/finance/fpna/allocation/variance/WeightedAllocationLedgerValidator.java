package com.acme.finance.fpna.allocation.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted allocation ledger. */
public record WeightedAllocationLedgerValidator(List<WeightedAllocationLedgerRule> rules) {
    public List<String> validate(WeightedAllocationLedger item) {
        List<String> problems = new ArrayList<>();
        for (WeightedAllocationLedgerRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedAllocationLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedAllocationLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedAllocationLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
