package com.acme.finance.regreport.validation.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a validation baseline. */
public record ValidationBaselineValidator(List<ValidationBaselineRule> rules) {
    public List<String> validate(ValidationBaseline item) {
        List<String> problems = new ArrayList<>();
        for (ValidationBaselineRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ValidationBaseline item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ValidationBaseline> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ValidationBaseline item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
