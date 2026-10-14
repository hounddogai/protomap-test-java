package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict filing checkpoint. */
public record StrictFilingCheckpointValidator(List<StrictFilingCheckpointRule> rules) {
    public List<String> validate(StrictFilingCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (StrictFilingCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictFilingCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictFilingCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictFilingCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
