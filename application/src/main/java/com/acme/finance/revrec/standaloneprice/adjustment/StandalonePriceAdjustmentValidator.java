package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a standalone price adjustment. */
public record StandalonePriceAdjustmentValidator(List<StandalonePriceAdjustmentRule> rules) {
    public List<String> validate(StandalonePriceAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (StandalonePriceAdjustmentRule rule : rules) {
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

    public void requireValid(StandalonePriceAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StandalonePriceAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StandalonePriceAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
