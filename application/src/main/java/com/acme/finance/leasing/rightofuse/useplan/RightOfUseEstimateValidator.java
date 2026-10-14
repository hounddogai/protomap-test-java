package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a right of use estimate. */
public record RightOfUseEstimateValidator(List<RightOfUseEstimateRule> rules) {
    public List<String> validate(RightOfUseEstimate item) {
        List<String> problems = new ArrayList<>();
        for (RightOfUseEstimateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RightOfUseEstimate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RightOfUseEstimate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RightOfUseEstimate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
