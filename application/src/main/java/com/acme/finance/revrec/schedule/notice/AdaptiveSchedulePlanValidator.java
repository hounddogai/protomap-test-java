package com.acme.finance.revrec.schedule.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive schedule plan. */
public record AdaptiveSchedulePlanValidator(List<AdaptiveSchedulePlanRule> rules) {
    public List<String> validate(AdaptiveSchedulePlan item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveSchedulePlanRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveSchedulePlan item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveSchedulePlan> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveSchedulePlan item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
