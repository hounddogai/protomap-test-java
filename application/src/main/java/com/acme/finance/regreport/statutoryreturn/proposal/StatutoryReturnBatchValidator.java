package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a statutory return batch. */
public record StatutoryReturnBatchValidator(List<StatutoryReturnBatchRule> rules) {
    public List<String> validate(StatutoryReturnBatch item) {
        List<String> problems = new ArrayList<>();
        for (StatutoryReturnBatchRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StatutoryReturnBatch item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StatutoryReturnBatch> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StatutoryReturnBatch item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
