package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a purchase card slot. */
public record PurchaseCardSlotValidator(List<PurchaseCardSlotRule> rules) {
    public List<String> validate(PurchaseCardSlot item) {
        List<String> problems = new ArrayList<>();
        for (PurchaseCardSlotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PurchaseCardSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PurchaseCardSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PurchaseCardSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
