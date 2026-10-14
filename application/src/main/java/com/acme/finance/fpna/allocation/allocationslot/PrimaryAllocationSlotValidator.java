package com.acme.finance.fpna.allocation.allocationslot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary allocation slot. */
public record PrimaryAllocationSlotValidator(List<PrimaryAllocationSlotRule> rules) {
    public List<String> validate(PrimaryAllocationSlot item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryAllocationSlotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryAllocationSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryAllocationSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryAllocationSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
