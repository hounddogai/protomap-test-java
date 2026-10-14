package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped tax return slot. */
public record CappedTaxReturnSlotValidator(List<CappedTaxReturnSlotRule> rules) {
    public List<String> validate(CappedTaxReturnSlot item) {
        List<String> problems = new ArrayList<>();
        for (CappedTaxReturnSlotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedTaxReturnSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedTaxReturnSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedTaxReturnSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
