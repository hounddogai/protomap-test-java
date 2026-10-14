package com.acme.finance.taxops.taxreturn.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tax return batch. */
public record TaxReturnBatchValidator(List<TaxReturnBatchRule> rules) {
    public List<String> validate(TaxReturnBatch item) {
        List<String> problems = new ArrayList<>();
        for (TaxReturnBatchRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TaxReturnBatch item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TaxReturnBatch> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TaxReturnBatch item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
