package com.acme.finance.leasing.rightofuse.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a right of use milestone. */
public record RightOfUseMilestoneValidator(List<RightOfUseMilestoneRule> rules) {
    public List<String> validate(RightOfUseMilestone item) {
        List<String> problems = new ArrayList<>();
        for (RightOfUseMilestoneRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RightOfUseMilestone item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RightOfUseMilestone> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RightOfUseMilestone item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
