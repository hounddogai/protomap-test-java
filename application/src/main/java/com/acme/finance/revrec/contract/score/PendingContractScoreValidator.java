package com.acme.finance.revrec.contract.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending contract score. */
public record PendingContractScoreValidator(List<PendingContractScoreRule> rules) {
    public List<String> validate(PendingContractScore item) {
        List<String> problems = new ArrayList<>();
        for (PendingContractScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingContractScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingContractScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingContractScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
