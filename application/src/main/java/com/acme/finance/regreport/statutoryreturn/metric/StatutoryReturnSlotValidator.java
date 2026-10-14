package com.acme.finance.regreport.statutoryreturn.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a statutory return slot. */
public record StatutoryReturnSlotValidator(List<StatutoryReturnSlotRule> rules) {
    public List<String> validate(StatutoryReturnSlot item) {
        List<String> problems = new ArrayList<>();
        for (StatutoryReturnSlotRule rule : rules) {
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

    public void requireValid(StatutoryReturnSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StatutoryReturnSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StatutoryReturnSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
