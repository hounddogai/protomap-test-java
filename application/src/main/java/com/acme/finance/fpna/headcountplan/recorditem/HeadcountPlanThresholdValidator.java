package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a headcount plan threshold. */
public record HeadcountPlanThresholdValidator(List<HeadcountPlanThresholdRule> rules) {
    public List<String> validate(HeadcountPlanThreshold item) {
        List<String> problems = new ArrayList<>();
        for (HeadcountPlanThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(HeadcountPlanThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<HeadcountPlanThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (HeadcountPlanThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
