package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global accrual slot. */
public record GlobalAccrualSlotValidator(List<GlobalAccrualSlotRule> rules) {
    public List<String> validate(GlobalAccrualSlot item) {
        List<String> problems = new ArrayList<>();
        for (GlobalAccrualSlotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalAccrualSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalAccrualSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalAccrualSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
