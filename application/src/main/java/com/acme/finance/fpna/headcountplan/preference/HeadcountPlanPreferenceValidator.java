package com.acme.finance.fpna.headcountplan.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a headcount plan preference. */
public record HeadcountPlanPreferenceValidator(List<HeadcountPlanPreferenceRule> rules) {
    public List<String> validate(HeadcountPlanPreference item) {
        List<String> problems = new ArrayList<>();
        for (HeadcountPlanPreferenceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(HeadcountPlanPreference item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<HeadcountPlanPreference> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (HeadcountPlanPreference item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
