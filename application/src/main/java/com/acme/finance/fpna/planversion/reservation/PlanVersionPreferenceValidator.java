package com.acme.finance.fpna.planversion.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a plan version preference. */
public record PlanVersionPreferenceValidator(List<PlanVersionPreferenceRule> rules) {
    public List<String> validate(PlanVersionPreference item) {
        List<String> problems = new ArrayList<>();
        for (PlanVersionPreferenceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PlanVersionPreference item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PlanVersionPreference> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PlanVersionPreference item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
