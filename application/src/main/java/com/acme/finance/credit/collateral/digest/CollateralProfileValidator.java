package com.acme.finance.credit.collateral.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a collateral profile. */
public record CollateralProfileValidator(List<CollateralProfileRule> rules) {
    public List<String> validate(CollateralProfile item) {
        List<String> problems = new ArrayList<>();
        for (CollateralProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CollateralProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CollateralProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CollateralProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
