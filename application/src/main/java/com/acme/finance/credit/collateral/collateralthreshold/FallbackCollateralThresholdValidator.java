package com.acme.finance.credit.collateral.collateralthreshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback collateral threshold. */
public record FallbackCollateralThresholdValidator(List<FallbackCollateralThresholdRule> rules) {
    public List<String> validate(FallbackCollateralThreshold item) {
        List<String> problems = new ArrayList<>();
        for (FallbackCollateralThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackCollateralThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackCollateralThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackCollateralThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
