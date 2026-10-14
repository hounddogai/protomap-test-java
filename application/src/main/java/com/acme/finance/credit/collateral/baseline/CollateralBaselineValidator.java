package com.acme.finance.credit.collateral.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a collateral baseline. */
public record CollateralBaselineValidator(List<CollateralBaselineRule> rules) {
    public List<String> validate(CollateralBaseline item) {
        List<String> problems = new ArrayList<>();
        for (CollateralBaselineRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CollateralBaseline item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CollateralBaseline> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CollateralBaseline item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
