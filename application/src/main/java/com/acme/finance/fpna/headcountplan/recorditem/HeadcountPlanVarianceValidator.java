package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a headcount plan variance. */
public record HeadcountPlanVarianceValidator(List<HeadcountPlanVarianceRule> rules) {
    public List<String> validate(HeadcountPlanVariance item) {
        List<String> problems = new ArrayList<>();
        for (HeadcountPlanVarianceRule rule : rules) {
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

    public void requireValid(HeadcountPlanVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<HeadcountPlanVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (HeadcountPlanVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
