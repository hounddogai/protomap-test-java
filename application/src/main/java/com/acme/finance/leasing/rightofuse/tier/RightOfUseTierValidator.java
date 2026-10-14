package com.acme.finance.leasing.rightofuse.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a right of use tier. */
public record RightOfUseTierValidator(List<RightOfUseTierRule> rules) {
    public List<String> validate(RightOfUseTier item) {
        List<String> problems = new ArrayList<>();
        for (RightOfUseTierRule rule : rules) {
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

    public void requireValid(RightOfUseTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RightOfUseTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RightOfUseTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
