package com.acme.finance.credit.limitbreach.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a limit breach batch. */
public record LimitBreachBatchValidator(List<LimitBreachBatchRule> rules) {
    public List<String> validate(LimitBreachBatch item) {
        List<String> problems = new ArrayList<>();
        for (LimitBreachBatchRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LimitBreachBatch item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LimitBreachBatch> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LimitBreachBatch item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
