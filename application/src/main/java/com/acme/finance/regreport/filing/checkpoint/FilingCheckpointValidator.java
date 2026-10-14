package com.acme.finance.regreport.filing.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a filing checkpoint. */
public record FilingCheckpointValidator(List<FilingCheckpointRule> rules) {
    public List<String> validate(FilingCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (FilingCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FilingCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FilingCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FilingCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
