package com.acme.finance.leasing.rightofuse.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped right of use plan. */
public record CappedRightOfUsePlanValidator(List<CappedRightOfUsePlanRule> rules) {
    public List<String> validate(CappedRightOfUsePlan item) {
        List<String> problems = new ArrayList<>();
        for (CappedRightOfUsePlanRule rule : rules) {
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

    public void requireValid(CappedRightOfUsePlan item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedRightOfUsePlan> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedRightOfUsePlan item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
