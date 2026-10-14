package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a right of use score. */
public record RightOfUseScoreValidator(List<RightOfUseScoreRule> rules) {
    public List<String> validate(RightOfUseScore item) {
        List<String> problems = new ArrayList<>();
        for (RightOfUseScoreRule rule : rules) {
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

    public void requireValid(RightOfUseScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RightOfUseScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RightOfUseScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
