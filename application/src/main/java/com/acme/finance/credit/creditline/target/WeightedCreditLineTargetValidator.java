package com.acme.finance.credit.creditline.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a weighted credit line target. */
public record WeightedCreditLineTargetValidator(List<WeightedCreditLineTargetRule> rules) {
    public List<String> validate(WeightedCreditLineTarget item) {
        List<String> problems = new ArrayList<>();
        for (WeightedCreditLineTargetRule rule : rules) {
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

    public void requireValid(WeightedCreditLineTarget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WeightedCreditLineTarget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WeightedCreditLineTarget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
