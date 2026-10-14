package com.acme.finance.fpna.headcountplan.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a headcount plan baseline. */
public record HeadcountPlanBaselineValidator(List<HeadcountPlanBaselineRule> rules) {
    public List<String> validate(HeadcountPlanBaseline item) {
        List<String> problems = new ArrayList<>();
        for (HeadcountPlanBaselineRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(HeadcountPlanBaseline item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<HeadcountPlanBaseline> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (HeadcountPlanBaseline item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
