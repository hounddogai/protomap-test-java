package com.acme.finance.spendctl.purchasecard.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy purchase card slot. */
public record LegacyPurchaseCardSlotValidator(List<LegacyPurchaseCardSlotRule> rules) {
    public List<String> validate(LegacyPurchaseCardSlot item) {
        List<String> problems = new ArrayList<>();
        for (LegacyPurchaseCardSlotRule rule : rules) {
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

    public void requireValid(LegacyPurchaseCardSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyPurchaseCardSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyPurchaseCardSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
