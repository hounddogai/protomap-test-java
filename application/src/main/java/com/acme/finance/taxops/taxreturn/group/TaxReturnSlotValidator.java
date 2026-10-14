package com.acme.finance.taxops.taxreturn.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tax return slot. */
public record TaxReturnSlotValidator(List<TaxReturnSlotRule> rules) {
    public List<String> validate(TaxReturnSlot item) {
        List<String> problems = new ArrayList<>();
        for (TaxReturnSlotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TaxReturnSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TaxReturnSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TaxReturnSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
