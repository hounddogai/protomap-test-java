package com.acme.finance.revrec.schedule.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a schedule batch. */
public record ScheduleBatchValidator(List<ScheduleBatchRule> rules) {
    public List<String> validate(ScheduleBatch item) {
        List<String> problems = new ArrayList<>();
        for (ScheduleBatchRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduleBatch item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduleBatch> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduleBatch item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
