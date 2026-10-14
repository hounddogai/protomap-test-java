package com.acme.finance.regreport.validation.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a validation cycle. */
public record ValidationCycleValidator(List<ValidationCycleRule> rules) {
    public List<String> validate(ValidationCycle item) {
        List<String> problems = new ArrayList<>();
        for (ValidationCycleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ValidationCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ValidationCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ValidationCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
