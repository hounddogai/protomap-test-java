package com.acme.finance.taxops.withholding.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched withholding threshold. */
public record BatchedWithholdingThresholdValidator(List<BatchedWithholdingThresholdRule> rules) {
    public List<String> validate(BatchedWithholdingThreshold item) {
        List<String> problems = new ArrayList<>();
        for (BatchedWithholdingThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedWithholdingThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedWithholdingThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedWithholdingThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
