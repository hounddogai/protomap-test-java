package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary statutory return batch. */
public record PrimaryStatutoryReturnBatchValidator(List<PrimaryStatutoryReturnBatchRule> rules) {
    public List<String> validate(PrimaryStatutoryReturnBatch item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryStatutoryReturnBatchRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryStatutoryReturnBatch item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryStatutoryReturnBatch> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryStatutoryReturnBatch item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
