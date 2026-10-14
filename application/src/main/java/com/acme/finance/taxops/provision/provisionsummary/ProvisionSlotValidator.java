package com.acme.finance.taxops.provision.provisionsummary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a provision slot. */
public record ProvisionSlotValidator(List<ProvisionSlotRule> rules) {
    public List<String> validate(ProvisionSlot item) {
        List<String> problems = new ArrayList<>();
        for (ProvisionSlotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ProvisionSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ProvisionSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ProvisionSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
