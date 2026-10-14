package com.acme.finance.fpna.driver.driverrule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted driver rule. */
public record WeightedDriverRuleValidator(List<WeightedDriverRuleRule> rules) {
    public List<String> validate(WeightedDriverRule item) {
        List<String> problems = new ArrayList<>();
        for (WeightedDriverRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WeightedDriverRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedDriverRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedDriverRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
