package com.acme.finance.credit.collateral.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched collateral bundle. */
public record BatchedCollateralBundleValidator(List<BatchedCollateralBundleRule> rules) {
    public List<String> validate(BatchedCollateralBundle item) {
        List<String> problems = new ArrayList<>();
        for (BatchedCollateralBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedCollateralBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedCollateralBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedCollateralBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
