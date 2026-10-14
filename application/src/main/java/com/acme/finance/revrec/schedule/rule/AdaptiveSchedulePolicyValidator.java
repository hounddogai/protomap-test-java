package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive schedule policy. */
public record AdaptiveSchedulePolicyValidator(List<AdaptiveSchedulePolicyRule> rules) {
    public List<String> validate(AdaptiveSchedulePolicy item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveSchedulePolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveSchedulePolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveSchedulePolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveSchedulePolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
