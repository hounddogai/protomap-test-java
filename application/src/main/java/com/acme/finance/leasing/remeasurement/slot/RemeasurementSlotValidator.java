package com.acme.finance.leasing.remeasurement.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a remeasurement slot. */
public record RemeasurementSlotValidator(List<RemeasurementSlotRule> rules) {
    public List<String> validate(RemeasurementSlot item) {
        List<String> problems = new ArrayList<>();
        for (RemeasurementSlotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RemeasurementSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RemeasurementSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RemeasurementSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
