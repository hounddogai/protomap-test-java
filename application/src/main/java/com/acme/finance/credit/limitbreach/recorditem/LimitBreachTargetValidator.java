package com.acme.finance.credit.limitbreach.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a limit breach target. */
public record LimitBreachTargetValidator(List<LimitBreachTargetRule> rules) {
    public List<String> validate(LimitBreachTarget item) {
        List<String> problems = new ArrayList<>();
        for (LimitBreachTargetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LimitBreachTarget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LimitBreachTarget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LimitBreachTarget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
