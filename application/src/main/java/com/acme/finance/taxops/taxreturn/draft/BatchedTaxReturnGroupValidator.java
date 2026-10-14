package com.acme.finance.taxops.taxreturn.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched tax return group. */
public record BatchedTaxReturnGroupValidator(List<BatchedTaxReturnGroupRule> rules) {
    public List<String> validate(BatchedTaxReturnGroup item) {
        List<String> problems = new ArrayList<>();
        for (BatchedTaxReturnGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedTaxReturnGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedTaxReturnGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedTaxReturnGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
