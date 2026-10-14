package com.acme.finance.credit.collateral.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending collateral threshold. */
public record PendingCollateralThresholdValidator(List<PendingCollateralThresholdRule> rules) {
    public List<String> validate(PendingCollateralThreshold item) {
        List<String> problems = new ArrayList<>();
        for (PendingCollateralThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingCollateralThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingCollateralThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingCollateralThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
