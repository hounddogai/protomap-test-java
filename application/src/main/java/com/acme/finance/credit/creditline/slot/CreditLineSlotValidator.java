package com.acme.finance.credit.creditline.slot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a credit line slot. */
public record CreditLineSlotValidator(List<CreditLineSlotRule> rules) {
    public List<String> validate(CreditLineSlot item) {
        List<String> problems = new ArrayList<>();
        for (CreditLineSlotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CreditLineSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CreditLineSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CreditLineSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
