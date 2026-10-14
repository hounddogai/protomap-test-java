package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a headcount plan group. */
public record HeadcountPlanGroupValidator(List<HeadcountPlanGroupRule> rules) {
    public List<String> validate(HeadcountPlanGroup item) {
        List<String> problems = new ArrayList<>();
        for (HeadcountPlanGroupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(HeadcountPlanGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<HeadcountPlanGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (HeadcountPlanGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
