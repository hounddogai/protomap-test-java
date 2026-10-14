package com.acme.finance.credit.collateral.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a collateral target. */
public record CollateralTargetValidator(List<CollateralTargetRule> rules) {
    public List<String> validate(CollateralTarget item) {
        List<String> problems = new ArrayList<>();
        for (CollateralTargetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CollateralTarget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CollateralTarget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CollateralTarget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
