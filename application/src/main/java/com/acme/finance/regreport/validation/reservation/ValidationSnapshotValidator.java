package com.acme.finance.regreport.validation.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a validation snapshot. */
public record ValidationSnapshotValidator(List<ValidationSnapshotRule> rules) {
    public List<String> validate(ValidationSnapshot item) {
        List<String> problems = new ArrayList<>();
        for (ValidationSnapshotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ValidationSnapshot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ValidationSnapshot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ValidationSnapshot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
