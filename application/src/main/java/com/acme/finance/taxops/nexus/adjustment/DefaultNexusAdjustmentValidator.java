package com.acme.finance.taxops.nexus.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default nexus adjustment. */
public record DefaultNexusAdjustmentValidator(List<DefaultNexusAdjustmentRule> rules) {
    public List<String> validate(DefaultNexusAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (DefaultNexusAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultNexusAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultNexusAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultNexusAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
