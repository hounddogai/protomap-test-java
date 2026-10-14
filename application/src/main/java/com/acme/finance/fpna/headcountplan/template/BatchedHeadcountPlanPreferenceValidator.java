package com.acme.finance.fpna.headcountplan.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched headcount plan preference. */
public record BatchedHeadcountPlanPreferenceValidator(List<BatchedHeadcountPlanPreferenceRule> rules) {
    public List<String> validate(BatchedHeadcountPlanPreference item) {
        List<String> problems = new ArrayList<>();
        for (BatchedHeadcountPlanPreferenceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedHeadcountPlanPreference item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedHeadcountPlanPreference> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedHeadcountPlanPreference item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
