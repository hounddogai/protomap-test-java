package com.acme.finance.cashmgmt.pool.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive pool slot. */
public record AdaptivePoolSlotValidator(List<AdaptivePoolSlotRule> rules) {
    public List<String> validate(AdaptivePoolSlot item) {
        List<String> problems = new ArrayList<>();
        for (AdaptivePoolSlotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptivePoolSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptivePoolSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptivePoolSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
