package com.acme.finance.fpna.planversion.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual plan version bundle. */
public record ManualPlanVersionBundleValidator(List<ManualPlanVersionBundleRule> rules) {
    public List<String> validate(ManualPlanVersionBundle item) {
        List<String> problems = new ArrayList<>();
        for (ManualPlanVersionBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualPlanVersionBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualPlanVersionBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualPlanVersionBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
