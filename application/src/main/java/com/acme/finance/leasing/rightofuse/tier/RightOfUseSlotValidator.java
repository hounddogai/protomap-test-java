package com.acme.finance.leasing.rightofuse.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a right of use slot. */
public record RightOfUseSlotValidator(List<RightOfUseSlotRule> rules) {
    public List<String> validate(RightOfUseSlot item) {
        List<String> problems = new ArrayList<>();
        for (RightOfUseSlotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RightOfUseSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RightOfUseSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RightOfUseSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
