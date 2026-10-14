package com.acme.finance.taxops.withholding.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a withholding checkpoint. */
public record WithholdingCheckpointValidator(List<WithholdingCheckpointRule> rules) {
    public List<String> validate(WithholdingCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (WithholdingCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WithholdingCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WithholdingCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WithholdingCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
