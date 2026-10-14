package com.acme.finance.closeops.reconciliation.threshold;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a reconciliation slot. */
public record ReconciliationSlotValidator(List<ReconciliationSlotRule> rules) {
    public List<String> validate(ReconciliationSlot item) {
        List<String> problems = new ArrayList<>();
        for (ReconciliationSlotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ReconciliationSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ReconciliationSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ReconciliationSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
