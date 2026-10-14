package com.acme.finance.regreport.validation.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched validation checkpoint. */
public record BatchedValidationCheckpointValidator(List<BatchedValidationCheckpointRule> rules) {
    public List<String> validate(BatchedValidationCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (BatchedValidationCheckpointRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(BatchedValidationCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedValidationCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedValidationCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
