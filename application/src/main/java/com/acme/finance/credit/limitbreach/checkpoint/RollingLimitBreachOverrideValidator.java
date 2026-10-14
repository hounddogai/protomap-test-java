package com.acme.finance.credit.limitbreach.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling limit breach override. */
public record RollingLimitBreachOverrideValidator(List<RollingLimitBreachOverrideRule> rules) {
    public List<String> validate(RollingLimitBreachOverride item) {
        List<String> problems = new ArrayList<>();
        for (RollingLimitBreachOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingLimitBreachOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingLimitBreachOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingLimitBreachOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
