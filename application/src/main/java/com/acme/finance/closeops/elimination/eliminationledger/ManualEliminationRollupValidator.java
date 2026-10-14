package com.acme.finance.closeops.elimination.eliminationledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual elimination rollup. */
public record ManualEliminationRollupValidator(List<ManualEliminationRollupRule> rules) {
    public List<String> validate(ManualEliminationRollup item) {
        List<String> problems = new ArrayList<>();
        for (ManualEliminationRollupRule rule : rules) {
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

    public void requireValid(ManualEliminationRollup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualEliminationRollup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualEliminationRollup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
