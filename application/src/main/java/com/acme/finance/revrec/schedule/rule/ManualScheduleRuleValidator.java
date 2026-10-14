package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual schedule rule. */
public record ManualScheduleRuleValidator(List<ManualScheduleRuleRule> rules) {
    public List<String> validate(ManualScheduleRule item) {
        List<String> problems = new ArrayList<>();
        for (ManualScheduleRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualScheduleRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualScheduleRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualScheduleRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
