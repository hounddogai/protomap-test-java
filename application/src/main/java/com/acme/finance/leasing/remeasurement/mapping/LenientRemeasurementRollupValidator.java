package com.acme.finance.leasing.remeasurement.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient remeasurement rollup. */
public record LenientRemeasurementRollupValidator(List<LenientRemeasurementRollupRule> rules) {
    public List<String> validate(LenientRemeasurementRollup item) {
        List<String> problems = new ArrayList<>();
        for (LenientRemeasurementRollupRule rule : rules) {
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

    public void requireValid(LenientRemeasurementRollup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientRemeasurementRollup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientRemeasurementRollup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
