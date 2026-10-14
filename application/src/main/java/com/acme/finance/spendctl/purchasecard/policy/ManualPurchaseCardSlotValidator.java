package com.acme.finance.spendctl.purchasecard.policy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual purchase card slot. */
public record ManualPurchaseCardSlotValidator(List<ManualPurchaseCardSlotRule> rules) {
    public List<String> validate(ManualPurchaseCardSlot item) {
        List<String> problems = new ArrayList<>();
        for (ManualPurchaseCardSlotRule rule : rules) {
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

    public void requireValid(ManualPurchaseCardSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualPurchaseCardSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualPurchaseCardSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
