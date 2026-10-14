package com.acme.finance.credit.creditline.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional credit line slot. */
public record RegionalCreditLineSlotValidator(List<RegionalCreditLineSlotRule> rules) {
    public List<String> validate(RegionalCreditLineSlot item) {
        List<String> problems = new ArrayList<>();
        for (RegionalCreditLineSlotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalCreditLineSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalCreditLineSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalCreditLineSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
