package com.acme.finance.regreport.validation.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a validation checkpoint. */
public record ValidationCheckpointValidator(List<ValidationCheckpointRule> rules) {
    public List<String> validate(ValidationCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (ValidationCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ValidationCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ValidationCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ValidationCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
