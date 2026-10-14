package com.acme.finance.credit.collateral.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a collateral checkpoint. */
public record CollateralCheckpointValidator(List<CollateralCheckpointRule> rules) {
    public List<String> validate(CollateralCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (CollateralCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CollateralCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CollateralCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CollateralCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
