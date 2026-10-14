package com.acme.finance.closeops.elimination.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a elimination adjustment. */
public record EliminationAdjustmentValidator(List<EliminationAdjustmentRule> rules) {
    public List<String> validate(EliminationAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (EliminationAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(EliminationAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<EliminationAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (EliminationAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
