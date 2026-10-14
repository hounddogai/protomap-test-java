package com.acme.finance.revrec.standaloneprice.ledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a standalone price override. */
public record StandalonePriceOverrideValidator(List<StandalonePriceOverrideRule> rules) {
    public List<String> validate(StandalonePriceOverride item) {
        List<String> problems = new ArrayList<>();
        for (StandalonePriceOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StandalonePriceOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StandalonePriceOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StandalonePriceOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
