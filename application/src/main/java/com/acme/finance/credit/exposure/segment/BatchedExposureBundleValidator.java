package com.acme.finance.credit.exposure.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched exposure bundle. */
public record BatchedExposureBundleValidator(List<BatchedExposureBundleRule> rules) {
    public List<String> validate(BatchedExposureBundle item) {
        List<String> problems = new ArrayList<>();
        for (BatchedExposureBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedExposureBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedExposureBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedExposureBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
