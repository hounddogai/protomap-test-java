package com.acme.finance.taxops.nexus.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default nexus batch. */
public record DefaultNexusBatchValidator(List<DefaultNexusBatchRule> rules) {
    public List<String> validate(DefaultNexusBatch item) {
        List<String> problems = new ArrayList<>();
        for (DefaultNexusBatchRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultNexusBatch item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultNexusBatch> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultNexusBatch item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
