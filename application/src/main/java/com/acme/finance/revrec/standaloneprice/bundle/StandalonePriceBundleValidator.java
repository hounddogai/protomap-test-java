package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a standalone price bundle. */
public record StandalonePriceBundleValidator(List<StandalonePriceBundleRule> rules) {
    public List<String> validate(StandalonePriceBundle item) {
        List<String> problems = new ArrayList<>();
        for (StandalonePriceBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StandalonePriceBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StandalonePriceBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StandalonePriceBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
