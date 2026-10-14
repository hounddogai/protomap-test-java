package com.acme.finance.investor.capitalcall.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global capital call slot. */
public record GlobalCapitalCallSlotValidator(List<GlobalCapitalCallSlotRule> rules) {
    public List<String> validate(GlobalCapitalCallSlot item) {
        List<String> problems = new ArrayList<>();
        for (GlobalCapitalCallSlotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalCapitalCallSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalCapitalCallSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalCapitalCallSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
