package com.acme.finance.closeops.elimination.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending elimination slot. */
public record PendingEliminationSlotValidator(List<PendingEliminationSlotRule> rules) {
    public List<String> validate(PendingEliminationSlot item) {
        List<String> problems = new ArrayList<>();
        for (PendingEliminationSlotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PendingEliminationSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingEliminationSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingEliminationSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
