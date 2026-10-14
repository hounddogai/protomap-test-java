package com.acme.finance.regreport.statutoryreturn.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default statutory return slot. */
public record DefaultStatutoryReturnSlotValidator(List<DefaultStatutoryReturnSlotRule> rules) {
    public List<String> validate(DefaultStatutoryReturnSlot item) {
        List<String> problems = new ArrayList<>();
        for (DefaultStatutoryReturnSlotRule rule : rules) {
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

    public void requireValid(DefaultStatutoryReturnSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultStatutoryReturnSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultStatutoryReturnSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
